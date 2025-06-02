#!/bin/sh
# This will work for a maven repository
# First copy the rewrite config to the target directory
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
            COMMIT=true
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

# Drop the rewrite config into the target directory for openrewrite to find it
cp ./scripts/config/rewrite.yml $WORKING_DIR/rewrite.yml
# Maven must be run from project base
cd $WORKING_DIR

TIMESTRING=$(date +%M_%d_%Y-%H_%m_%S)
LOG_PREFIX=openrewrite_log_${TIMESTRING}
# Kick off a dry run
mvn -U org.openrewrite.maven:rewrite-maven-plugin:dryRun \
  -Drewrite.recipeArtifactCoordinates=org.openrewrite.recipe:rewrite-migrate-java:RELEASE,org.openrewrite.recipe:rewrite-java-security:RELEASE,org.openrewrite.recipe:rewrite-spring:RELEASE \
  -Drewrite.activeRecipes=dash.rewrite.spring.boot.upgrade_21 \
  2>&1 | tee ${LOG_PREFIX}.dryrun.txt

echo "Commit to upgrade: $COMMIT"

if [ "$COMMIT" = true ]; then
    echo "Running upgrade ..."
mvn -U org.openrewrite.maven:rewrite-maven-plugin:run \
  -Drewrite.recipeArtifactCoordinates=org.openrewrite.recipe:rewrite-migrate-java:RELEASE,org.openrewrite.recipe:rewrite-java-security:RELEASE,org.openrewrite.recipe:rewrite-spring:RELEASE \
  -Drewrite.activeRecipes=dash.rewrite.spring.boot.upgrade_21 \
  2>&1 | tee ${LOG_PREFIX}.commit.txt
else
    echo "Dry run mode: skipping upgrade"
fi

