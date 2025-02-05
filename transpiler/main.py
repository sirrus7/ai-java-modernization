import os
from antlr4 import *
from antlr_gen.Java8Lexer import Java8Lexer
from antlr_gen.Java8Parser import Java8Parser
import json
import argparse
import typer
from code_cleanup.cleanup import apply_llm_to_dir

from ast_tools.ast_builder import ASTBuilder

def parse_file(file_path):
    try:
        input_stream = FileStream(file_path, encoding="utf-8")
        lexer = Java8Lexer(input_stream)
        token_stream = CommonTokenStream(lexer)
        parser = Java8Parser(token_stream)
        tree = parser.compilationUnit()
        # For storage, we convert the tree to a string representation
        return tree.toStringTree(recog=parser)
    except Exception as e:
        print(f"Error parsing {file_path}: {e}")
        return None

def traverse_repo(root_dir):
    repo_tree = {}  # a dict mapping file paths to their parse tree string
    for dirpath, _, filenames in os.walk(root_dir):
        for filename in filenames:
            if filename.endswith(".java"):  # adjust extension as needed
                print(f"traversing filepath: {filename}")
                file_path = os.path.join(dirpath, filename)
                tree_str = parse_file(file_path)
                if tree_str is not None:
                    repo_tree[file_path] = tree_str
    return repo_tree

# def parse_args():
#     parser = argparse.ArgumentParser(description='Process Java repository path')
#     parser.add_argument(
#         '--repo-path',
#         type=str,
#         required=True,
#         help='Path to the root of the Java repository'
#     )
    
#     return parser.parse_args()

app = typer.Typer()

@app.command()
def llm_cleanup(
    dir_path: str = typer.Option(..., help="Path to the code directory"),
):
    extensions = [".java"]
    apply_llm_to_dir(dir_path, extensions=extensions)

@app.command()
def parse_repo(
    dir_path: str = typer.Option(..., help="Path to the repository")
):
    parsed_repo = traverse_repo(dir_path)
    print("Repo parsed")
    ast_builder = ASTBuilder()
    for file_path in parsed_repo:
        tree = parsed_repo[file_path]
        ast_builder.visit(tree)
    # For example, store the result as JSON
    with open("parsed_repo.json", "w", encoding="utf-8") as f:
        json.dump(parsed_repo, f, indent=2)




if __name__ == "__main__":
    app()
    # args = parse_args()
    # root = args.repo_path
    # print(f"Parsing repo at: {root}")
    # parsed_repo = traverse_repo(root)
    # print("Repo parsed")
    # ast_builder = ASTBuilder()
    # for file_path in parsed_repo:
    #     tree = parsed_repo[file_path]
    #     ast_builder.visit(tree)
    # # For example, store the result as JSON
    # with open("parsed_repo.json", "w", encoding="utf-8") as f:
    #     json.dump(parsed_repo, f, indent=2)