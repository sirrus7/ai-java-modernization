#!/bin/sh

# Initialize variables
WORKING_DIR=""
COMMIT=false

# Function to display usage
usage() {
    echo "Usage: $0 --working-dir <directory> [--commit]"
    echo ""
    echo "Options:"
    echo "  --working-dir    Specify the working directory (required)"
    echo "  --commit   Generate and persist tests and coverage"
    echo "  -h, --help       Show this help message"
    echo ""
    echo "Example:"
    echo "  $0 --working-dir /path/to/project"
    echo "  $0 --working-dir /path/to/project --commit"
    exit 1
}

# Parse command line arguments
while [ $# -gt 0 ]; do
    case $1 in
        --working-dir)
            if [ -n "$2" ] && [ "${2#-}" = "$2" ]; then
                WORKING_DIR="$2"
                shift 2
            else
                echo "Error: --working-dir requires a value"
                usage
            fi
            ;;
        --commit)
            $COMMIT=true
            shift
            ;;
        -h|--help)
            usage
            ;;
        *)
            echo "Error: Unknown option '$1'"
            usage
            ;;
    esac
done

# Check if required arguments are provided
if [ -z "$WORKING_DIR" ]; then
    echo "Error: --working-dir is required"
    usage
fi

# Validate that working directory exists
if [ ! -d "$WORKING_DIR" ]; then
    echo "Error: Working directory '$WORKING_DIR' does not exist"
    exit 1
fi

echo "Working directory: $WORKING_DIR"
echo "Commit to generate: $COMMIT"

# Ensure license is activated
# Ensure that you have set DIFFBLUE_LICENSE_KEY in your shell environment
dcover activate

# Run preflight checks (will exit non-zero if environment is invalid)
# Must target a java 8,11, 17, 21 project
dcover create --preflight --working-directory "$WORKING_DIR"

if [ "$COMMIT" = true ]; then
    echo "Running dcover create..."
    dcover create --working-directory "$WORKING_DIR"
else
    echo "Dry run mode: skipping dcover create"
fi