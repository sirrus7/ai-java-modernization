#!/bin/bash

# Check if a file path is provided
if [ $# -ne 1 ]; then
    echo "Usage: $0 <file>"
    exit 1
fi

FILE="$1"

# Check if the file exists
if [ ! -f "$FILE" ]; then
    echo "Error: File not found!"
    exit 1
fi

# Run inline Python to count tokens using tiktoken
# Requires installation of tiktoken
TOKEN_COUNT=$(python3 - <<EOF
import sys
import tiktoken

# Load the encoding model (adjust as needed)
encoding = tiktoken.get_encoding("cl100k_base")  # Change model if needed

# Read file content
with open("$FILE", "r", encoding="utf-8") as f:
    content = f.read()

# Count tokens
token_count = len(encoding.encode(content))
print(token_count)
EOF
)

echo "Token count: $TOKEN_COUNT"