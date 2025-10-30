#!/usr/bin/env python3
"""
Apply Java style guide using Claude API with prompt caching.

Usage:
    python apply_style_guide.py --dir <source_dir> --style-guide <style_guide_file>
"""

import os
import sys
import glob
import argparse
from anthropic import Anthropic


def load_style_guide(style_guide_path):
    """Load style guide from file."""
    if not os.path.exists(style_guide_path):
        print(f"❌ Style guide file not found: {style_guide_path}")
        sys.exit(1)

    with open(style_guide_path, 'r', encoding='utf-8') as f:
        return f.read()


def find_java_files(directory, skip_tests=False):
    """Find all Java files in directory recursively."""
    pattern = os.path.join(directory, '**', '*.java')
    all_files = glob.glob(pattern, recursive=True)

    if skip_tests:
        # Filter out test files
        all_files = [f for f in all_files if '/test/' not in f and '\\test\\' not in f]

    return all_files


def apply_style_to_file(client, file_path, style_guide):
    """Apply style guide to a single Java file using Claude."""
    with open(file_path, 'r', encoding='utf-8') as f:
        original_code = f.read()

    try:
        response = client.messages.create(
            model="claude-sonnet-4-20250514",
            max_tokens=4096,
            temperature=0.1,
            system=[
                {
                    "type": "text",
                    "text": f"You are a Java code formatter. Apply this style guide:\n\n{style_guide}",
                    "cache_control": {"type": "ephemeral"}  # Cache the style guide
                },
                {
                    "type": "text",
                    "text": "CRITICAL: Only make changes required by the style guide. Do not refactor logic or change business behavior. Return ONLY the corrected Java code without markdown formatting or explanations."
                }
            ],
            messages=[{
                "role": "user",
                "content": f"Apply the style guide to this Java file:\n\n{original_code}"
            }]
        )

        modified_code = response.content[0].text.strip()

        # Remove markdown code fences if Claude added them
        if modified_code.startswith('```'):
            lines = modified_code.split('\n')
            # Remove first line if it's ```java or ```
            if lines[0].startswith('```'):
                lines = lines[1:]
            # Remove last line if it's ```
            if lines and lines[-1].strip() == '```':
                lines = lines[:-1]
            modified_code = '\n'.join(lines)

        # Check if file actually changed
        if modified_code == original_code:
            return False, None

        # Write changes
        with open(file_path, 'w', encoding='utf-8') as f:
            f.write(modified_code)

        # Return cache stats
        usage = response.usage
        cache_stats = None
        if hasattr(usage, 'cache_read_input_tokens'):
            cache_stats = {
                'cached': usage.cache_read_input_tokens,
                'new': usage.input_tokens
            }

        return True, cache_stats

    except Exception as e:
        print(f"   ❌ Error processing file: {e}")
        return False, None


def main():
    parser = argparse.ArgumentParser(description='Apply Java style guide using Claude API')
    parser.add_argument('--dir', required=True, help='Source directory containing Java files')
    parser.add_argument('--style-guide', required=True, help='Path to style guide file')
    parser.add_argument('--skip-tests', action='store_true', help='Skip test files (files in src/test/)')

    args = parser.parse_args()

    # Validate API key
    api_key = os.environ.get('ANTHROPIC_API_KEY')
    if not api_key:
        print("❌ ANTHROPIC_API_KEY environment variable not set")
        sys.exit(1)

    # Load style guide
    print(f"📖 Loading style guide from: {args.style_guide}")
    style_guide = load_style_guide(args.style_guide)

    # Find Java files
    print(f"🔍 Searching for Java files in: {args.dir}")
    if args.skip_tests:
        print("⏭️  Skipping test files (src/test/)")
    java_files = find_java_files(args.dir, skip_tests=args.skip_tests)

    if not java_files:
        print(f"⚠️  No Java files found in {args.dir}")
        return

    print(f"📊 Found {len(java_files)} Java files")
    print("━" * 60)

    # Initialize Claude client
    client = Anthropic(api_key=api_key)

    # Process each file
    modified_count = 0
    total_cached_tokens = 0

    for idx, file_path in enumerate(java_files, 1):
        relative_path = os.path.relpath(file_path, args.dir)
        print(f"\n[{idx}/{len(java_files)}] 🔍 {relative_path}")

        changed, cache_stats = apply_style_to_file(client, file_path, style_guide)

        if changed:
            print(f"   ✅ Updated")
            modified_count += 1
        else:
            print(f"   ⏭️  No changes needed")

        # Show cache efficiency
        if cache_stats:
            total_cached_tokens += cache_stats['cached']
            print(f"   💰 Cached tokens: {cache_stats['cached']:,}")

    # Summary
    print("\n" + "━" * 60)
    print(f"✅ Style guide application complete")
    print(f"   • Files processed: {len(java_files)}")
    print(f"   • Files modified: {modified_count}")
    print(f"   • Files unchanged: {len(java_files) - modified_count}")
    if total_cached_tokens > 0:
        print(f"   • Total cached tokens: {total_cached_tokens:,}")
        print(f"   💡 Prompt caching saved ~90% on {total_cached_tokens:,} tokens!")


if __name__ == '__main__':
    main()
