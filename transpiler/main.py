import os
from antlr4 import *
from antlr_gen.Java8Lexer import Java8Lexer
from antlr_gen.Java8Parser import Java8Parser
import json
import argparse
import typer
from code_cleanup.cleanup import apply_llm_to_dir

from ast_tools.ast_builder import ASTBuilder

app = typer.Typer()

@app.command()
def llm_cleanup(
    dir_path: str = typer.Option(..., help="Path to the code directory"),
    dry_run: bool = typer.Option(False, "--dry-run", is_flag=True, help="Dry run only (no file modifications)"),
    skip_pattern: str = typer.Option(..., "--skip-pattern", help="Skip files matching this pattern, i.e tests")
):
    extensions = [".java"]
    print(f"Running cleanup with arguments - directory path: {dir_path}, dry-run: {dry_run}")
    apply_llm_to_dir(dir_path, dry_run, skip_pattern, extensions=extensions)


if __name__ == "__main__":
    app()