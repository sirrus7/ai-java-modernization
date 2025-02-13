from openai import OpenAI
import json
import os
from typing import List
from code_cleanup.style_guide import STYLE_GUIDE

TARGET_MODEL = "gpt-4-turbo"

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

def apply_llm_to_dir(dir_path, dry_run, extensions: List[str]):
    print(f"cleanup with llm directory: {dir_path}")
    for dirpath, _, filenames in os.walk(dir_path):
        for filename in filenames:
            _, ext = os.path.splitext(filename)
            # print(f"examining filepath: {filename} with ext: {ext} for cleanup")
            if ext.lower() in extensions:  # adjust extension as needed
                # print(f"traversing filepath: {filename}")
                file_path = os.path.join(dirpath, filename)
                # print(f"cleaning up filepath: {file_path}")
                file_str = read_file_as_string(file_path)
                modified_code = get_modified_code(file_str, file_path)
                if file_str != modified_code:
                    if dry_run:
                        print(f"DRY_RUN - Modified filepath: {file_path}")
                    else:
                        print(f"Modified filepath: {file_path} overwriting file")
                        write_string_to_file(file_path, modified_code)

def get_modified_code(code, debug_file_path):

    prompt = f"""
    You are a code review assistant. Your task is to ensure the provided code complies with the following style guide:

    {STYLE_GUIDE}

    Review the code below and return the result using the specified function schema.

    Code:
    {code}

    You will return the results as specified in json
    """

    try:
        client = OpenAI(api_key=os.environ.get("OPENAI_API_KEY"))
        response = client.chat.completions.create(model=TARGET_MODEL,
        messages=[
            {"role": "system", "content": "You are a helpful code review assistant. Please ensure that any code you return is correctly quoted as a string. Do not use backticks"},
            {"role": "user", "content": prompt}
        ],
        functions=[
            {
                "name": "review_code",
                "description": "Review code for style guide compliance and suggest modifications if needed.",
                "parameters": {
                    "type": "object",
                    "properties": {
                        "status": {
                            "type": "string",
                            "enum": ["NO CHANGES NEEDED", "MODIFIED"]
                        },
                        "code": {
                            "type": "string",
                            "description": "The modified code if changes are needed."
                        }
                    },
                    "required": ["status"]
                },
            }
        ],
        function_call={"name": "review_code"},
        max_tokens=2000,
        response_format={"type": "json_object"},
        temperature=0.3
        )

        result = response.choices[0].message.function_call.arguments
        print(f"result: {result}")
        if result:
            result = json.loads(result)

            if result["status"] == "NO CHANGES NEEDED":
                print(f"No modifications made. File path: {debug_file_path}")
                return code
            elif result["status"] == "MODIFIED":
                print(f"Modifications were necessary. File path: {debug_file_path}. Here is the updated code:")
                return result.get("code", code)

        return code

    except Exception as e:
        print(f"An error occurred in cleanup script: {e}")
        raise e