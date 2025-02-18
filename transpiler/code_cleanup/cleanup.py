from openai import OpenAI
import json
import os
from typing import List
from code_cleanup.style_guide import STYLE_GUIDE
import time
import fnmatch
import subprocess

GPT_4_TURBO = "gpt-4-turbo"
GPT_4o = "gpt-4o"
GPT_4_32K = "gpt-4-32k"
GPT_35_TURBO = "gpt-3.5-turbo-1106"

TARGET_MODEL = GPT_4_TURBO

STRICT_JSON_FORMAT = True

JAVA_DIFF_TOOL = os.path.abspath("../java-ast-builder/target/java-ast-transformer-1.0-SNAPSHOT.jar")
print(f"Using Java AST Tool: {JAVA_DIFF_TOOL}")

if not os.path.exists(JAVA_DIFF_TOOL):
    raise FileNotFoundError(f"JAR file not found: {JAVA_DIFF_TOOL}")

ORIGINAL_DIR = "original_codebase"
WORKING_DIR = "working_codebase"
DIFF_FILE = "diffs.json"

class CleanupReadFileException(Exception):
    def __init__(self, *args: object) -> None:
        super().__init__(*args)

class CleanupWriteFileException(Exception):
    def __init__(self, *args: object) -> None:
        super().__init__(*args)

def read_file_as_string(file_path):
    try:
        with open(file_path, 'r', encoding='utf-8') as file:
            return file.read()
    except Exception as e:
        raise CleanupReadFileException(f"Error reading file: {e}") from e

def write_string_to_file(file_path, content):
    try:
        with open(file_path, 'w', encoding='utf-8') as file:
            file.write(content)
        print(f"Successfully overwritten the file: {file_path}")
    except Exception as e:
        raise CleanupWriteFileException(f"Error writing to file: {e}") from e
    
def is_ignored(file_path, ignore_pattern):
    return fnmatch.fnmatch(file_path, ignore_pattern)

def apply_llm_to_dir(dir_path: str, dry_run: bool, skip_pattern: str, extensions: List[str]):
    """
    Cleans up Java code in the specified directory using an LLM, while ensuring consistency 
    across refactored files with the Java AST tracking tool.
    
    :param dir_path: Root of the source directory.
    :param dry_run: If True, does not overwrite files.
    :param skip_pattern: Pattern to ignore specific files.
    :param extensions: List of file extensions to process.
    """
    global ORIGINAL_DIR, WORKING_DIR, DIFF_FILE
    ORIGINAL_DIR = dir_path  # Use provided directory as the source
    WORKING_DIR = os.path.join(dir_path, "working_codebase")
    DIFF_FILE = os.path.join(dir_path, "diffs.json")

    print(f"Initializing Java AST Diff Tool for directory: {ORIGINAL_DIR}")

    # Step 1️⃣: Initialize Java AST Tool
    try:
        subprocess.run(
            ["java", "-jar", JAVA_DIFF_TOOL, ORIGINAL_DIR, WORKING_DIR, DIFF_FILE, "--init"],
            check=True
        )
        print("✅ Java AST tool initialized successfully.")
    except subprocess.CalledProcessError as e:
        print(f"❌ Error initializing Java AST tool: {e}")
        return

    print(f"Cleanup with LLM in directory: {dir_path}")

    # Step 2️⃣: Process each file in the WORKING directory
    for dirpath, _, filenames in os.walk(WORKING_DIR):
        for filename in filenames:
            _, ext = os.path.splitext(filename)
            if ext.lower() in extensions:
                file_path = os.path.join(dirpath, filename)
                if is_ignored(file_path, skip_pattern):
                    print(f"Skipping file: {file_path}")
                    continue

                # Read file content
                file_str = read_file_as_string(file_path)

                # Get the latest cumulative diff
                cumulative_diff = get_cumulative_diff()

                # Pass the diff as context to the LLM
                modified_code = get_modified_code(file_str, file_path, cumulative_diff)

                # If changes were made, overwrite the file
                if file_str != modified_code:
                    if dry_run:
                        print(f"DRY_RUN - Modified file: {file_path}")
                    else:
                        print(f"Modified file: {file_path}, overwriting file")
                        write_string_to_file(file_path, modified_code)

                    # Track changes in the Java AST diff tool
                    subprocess.run(["java", "-jar", JAVA_DIFF_TOOL, ORIGINAL_DIR, WORKING_DIR, DIFF_FILE], check=True)

    # Step 3️⃣: Sync modified files back to original directory
    print("🔄 Syncing changed files back to the original directory...")
    sync_changed_files_back(ORIGINAL_DIR, WORKING_DIR)
    print("✅ All changes synced successfully!")

def get_modified_code(code, debug_file_path, cumulative_diff):
    """Sends code and cumulative diffs to LLM for cleanup."""
    start = time.time()

    prompt = f"""
    You are a code review assistant. Your task is to ensure the provided code complies with the following style guide:

    {STYLE_GUIDE}

    Additionally, ensure that any changes remain **consistent** with previous modifications as per the following diff:

    **Cumulative Diff**:
    {cumulative_diff}

    Review the code below and return the result using the specified function schema.

    Code:
    {code}
    """

    try:
        client = OpenAI(api_key=os.environ.get("OPENAI_API_KEY"))
        response = client.chat.completions.create(
            model=TARGET_MODEL,
            messages=[
                {"role": "system", "content": "You are a helpful code review assistant. You will return the results in valid JSON."},
                {"role": "system", "content": "You will not make arbitrary formatting changes. Only make changes if the style guide dictates them. Do not make any breaking changes like renaming public methods or changing their casing."},
                {"role": "user", "content": prompt}
            ],
            functions=[
                {
                    "name": "review_code",
                    "description": "Review code for style guide compliance and suggest modifications if needed.",
                    "parameters": {
                        "type": "object",
                        "properties": {
                            "status": {"type": "string", "enum": ["NO CHANGES NEEDED", "MODIFIED"]},
                            "code": {"type": "string", "description": "The modified code if changes are needed."}
                        },
                        "required": ["status"]
                    },
                }
            ],
            function_call={"name": "review_code"},
            max_tokens=2000,
            response_format={"type": "json_object" if STRICT_JSON_FORMAT else "text"},
            temperature=0.1
        )

        result = response.choices[0].message.function_call.arguments
        if result:
            result = json.loads(result)

            if result["status"] == "NO CHANGES NEEDED":
                print(f"No modifications made. File path: {debug_file_path}")
                return code
            elif result["status"] == "MODIFIED":
                print(f"Modifications were necessary. File path: {debug_file_path}")
                return result.get("code", code)

        return code

    except Exception as e:
        print(f"An error occurred in cleanup script: {e}")
        raise e
    finally:
        end = time.time()
        print(f"Elapsed time in seconds: {end - start}")

def get_cumulative_diff():
    """Calls the Java AST diffing tool and returns the latest cumulative diff."""
    try:
        result = subprocess.run(
            ["java", "-jar", JAVA_DIFF_TOOL, ORIGINAL_DIR, WORKING_DIR, DIFF_FILE],
            capture_output=True, text=True, check=True
        )
        print(f"Java AST diff tool output: {result.stdout}")
        
        # Read the latest diff from the diff file
        if os.path.exists(DIFF_FILE):
            with open(DIFF_FILE, "r", encoding="utf-8") as file:
                return file.read()
        else:
            return "{}"  # Return empty JSON if no diff exists
    except subprocess.CalledProcessError as e:
        print(f"Error running Java AST diff tool: {e}")
        return "{}"

def sync_changed_files_back(original_dir, working_dir):
    """
    Identifies modified files between original and working directories and copies only changed files back.
    """

    # Ensure paths are absolute
    original_dir = os.path.abspath(original_dir)
    working_dir = os.path.abspath(working_dir)

    src_main_java = os.path.join(original_dir, "src/main/java")
    working_main_java = os.path.join(working_dir, "src/main/java")

    # Ensure directories exist
    if not os.path.exists(src_main_java) or not os.path.exists(working_main_java):
        print(f"❌ Error: One or both directories do not exist:\nOriginal: {src_main_java}\nWorking: {working_main_java}")
        return

    print(f"🔍 Comparing changes between:\nOriginal: {src_main_java}\nWorking: {working_main_java}")

    try:
        # Step 1: Find changed files using git diff
        result = subprocess.run(
            ["git", "diff", "--name-only", "--no-index", src_main_java, working_main_java],
            capture_output=True,
            text=True,
            check=False
        )

        changed_files = result.stdout.strip().split("\n")

        if not changed_files or changed_files == ['']:
            print("✅ No changes detected. Everything is up to date.")
            return

        print(f"📋 Found {len(changed_files)} modified files.")

        # Step 2: Sync only changed files back using rsync
        print("🚀 Copying changed files back to original directory...")
        subprocess.run(
            ["rsync", "-av", "--checksum", f"{working_main_java}/", f"{src_main_java}/"],
            check=True
        )

        print("✅ Successfully synced changed files back to the original directory.")

    except subprocess.CalledProcessError as e:
        print(f"❌ Error running subprocess: {e}")
