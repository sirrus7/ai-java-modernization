STYLE_GUIDE = """
        1. Naming Conventions:
           - Classes: PascalCase (e.g., MyClass, DataProcessor).
           - private Methods/Variables: camelCase (e.g., calculateTotal, userName).
             For naming, Only refactor private method names and variables that aren't public
           - public Methods/Variables: PascalCase (e.g., GenerateObject, PersonName, DateTime)
           - Constants: UPPERCASE_WITH_UNDERSCORES (e.g., MAX_SIZE).

        2. Indentation:
           - 4 spaces per indentation level.

        3. There should always be a comment above a class to describe its constructor. Ensure this is present

        3. Braces:
           - Always use curly braces, even for single-line statements.

        4. Whitespace:
           - Single space after keywords (if, for, while).
           - No spaces between method names and parentheses.

        5. Line Length:
           - Limit to 100 characters.

        6. Imports:
           - Avoid wildcard imports; organize alphabetically.

        7. Comments:
           - Use Javadoc for public classes/methods.
           - Single-line: // comment, Multi-line: /* comment */.

        8. Error Handling:
           - Use specific exceptions, prefer try-with-resources.

        9. Best Practices:
           - Use StringBuilder for loops, make classes final if not subclassed.
        """