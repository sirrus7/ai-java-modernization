# Java Modernization Pipeline 🚀

**An automated, AI-powered pipeline for modernizing Java 8 applications to Java 21 with confidence**

## Overview

This production-ready pipeline automates the complete modernization journey from Java 8 to Java 21, combining cutting-edge AI tools with battle-tested migration recipes to ensure zero-downtime upgrades. The pipeline generates comprehensive test coverage, applies deterministic upgrades, validates functionality, and applies modern coding standards—all automatically.

### Key Features

- 🧪 **AI-Powered Test Generation** - Achieves ~80% code coverage using DiffBlue's reinforcement learning
- ⚡ **Deterministic Upgrades** - OpenRewrite recipes handle Java & Spring Boot migrations reliably
- ✨ **Intelligent Code Modernization** - Claude AI applies style guides and modern patterns
- ✅ **Continuous Validation** - Regression tests at every stage ensure functionality preservation
- 🤖 **Full Automation** - GitHub Actions workflow orchestrates the entire pipeline
- 📊 **Coverage Tracking** - JaCoCo reports measure test effectiveness throughout

## Pipeline Architecture

The modernization pipeline consists of five sequential stages:

```
┌─────────────────────────────────────────────────────────────┐
│  Stage 1: Generate Baseline Test Suite                     │
│  • Upgrade Spring Boot to 2.7.x for compatibility          │
│  • Switch to target Java runtime                           │
│  • Generate comprehensive tests with DiffBlue              │
│  • Measure baseline coverage                               │
└─────────────────────────────────────────────────────────────┘
                           ↓
┌─────────────────────────────────────────────────────────────┐
│  Stage 2: Apply OpenRewrite Modernization                  │
│  • Upgrade Java version (8→11/17/21)                       │
│  • Upgrade Spring Boot framework                           │
│  • Apply build compatibility fixes                         │
│  • Regenerate tests for modernized APIs                    │
└─────────────────────────────────────────────────────────────┘
                           ↓
┌─────────────────────────────────────────────────────────────┐
│  Stage 3: Run Regression Tests                             │
│  • Execute full test suite                                 │
│  • Verify functionality against baseline                   │
│  • Generate coverage reports                               │
└─────────────────────────────────────────────────────────────┘
                           ↓
┌─────────────────────────────────────────────────────────────┐
│  Stage 4: Apply LLM Style Guide                            │
│  • Apply modern Java patterns with Claude                  │
│  • Enforce style guide compliance                          │
│  • Update tests for styled code                            │
└─────────────────────────────────────────────────────────────┘
                           ↓
┌─────────────────────────────────────────────────────────────┐
│  Stage 5: Final Validation & PR Creation                   │
│  • Run complete test suite                                 │
│  • Upload coverage artifacts                               │
│  • Create pull request automatically                       │
└─────────────────────────────────────────────────────────────┘
```

## Quick Start

### Prerequisites

- **DiffBlue License Key** - [Get a trial license](https://www.diffblue.com/)
- **Anthropic API Key** - [Sign up for Claude access](https://www.anthropic.com/)
- **GitHub Personal Access Token** - With repo and workflow permissions
- **Java** - Versions 8, 11, 17, or 21 installed locally
- **Maven** - 3.6+ for local development

### Local Setup

1. **Clone the repository**
   ```bash
   git clone <your-repo-url>
   cd java-modernization-pipeline
   git submodule update --init --recursive
   ```

2. **Configure environment variables**
   ```bash
   cp env.template.sh .env.sh
   # Edit .env.sh and set your keys:
   # DIFFBLUE_LICENSE_KEY=your_key_here
   # ANTHROPIC_API_KEY=your_key_here
   
   source .env.sh
   ```

3. **Verify DiffBlue setup**
   ```bash
   bash scripts/run_diffblue.sh --working-dir ./springboot-java8
   ```

4. **Test OpenRewrite (dry run)**
   ```bash
   bash scripts/run_openrewrite.sh --working-dir ./springboot-java8
   ```

### GitHub Actions Setup

1. **Configure repository secrets** (Settings → Secrets and variables → Actions):
   - `DIFFBLUE_ACCESS_KEY` - Your DiffBlue license key
   - `ANTHROPIC_API_KEY` - Your Anthropic Claude API key
   - `GH_PAT` - Personal access token with repo permissions

2. **Trigger the pipeline** (Actions → Java Modernization Pipeline → Run workflow):
   - **Submodule branch**: The branch to modernize (default: `master`)
   - **Target Java version**: Choose 11, 17, or 21
   - **Create PR**: Check to automatically create a pull request

## Pipeline Stages Explained

### Stage 1: Generate Baseline Test Suite 🧪

**Purpose**: Establish a comprehensive test baseline before any code changes.

**What happens**:
- Upgrades Spring Boot to 2.7.x for compatibility with modern test frameworks
- Switches to target Java runtime environment
- Runs DiffBlue CLI (`dcover`) to generate near-complete test coverage
- Generates JaCoCo coverage reports for baseline measurement
- Commits generated tests to a new branch

**Key Technologies**:
- **DiffBlue Cover**: Uses reinforcement learning to generate executable, valid test code
- **JaCoCo**: Measures line and branch coverage
- **JUnit 5**: Modern testing framework

**Output**: Branch with ~80% test coverage protecting all business logic

---

### Stage 2: Apply OpenRewrite Modernization ⚡

**Purpose**: Deterministically upgrade Java version and framework dependencies.

**What happens**:
- Executes OpenRewrite recipes for Java migration (e.g., `UpgradeToJava21`)
- Upgrades Spring Boot framework (e.g., `UpgradeSpringBoot_3_3`)
- Applies compatibility fixes for deprecated APIs
- Updates Maven wrapper to 3.9.9
- Removes incompatible test dependencies
- Regenerates DiffBlue tests to match modernized APIs

**OpenRewrite Recipes Used**:
| Target Version | Java Recipe | Spring Boot Recipe |
|----------------|-------------|-------------------|
| Java 11 | `Java8toJava11` | None (stays on 2.7) |
| Java 17 | `UpgradeToJava17` | `UpgradeSpringBoot_3_2` |
| Java 21 | `UpgradeToJava21` | `UpgradeSpringBoot_3_3` |

**Key Technologies**:
- **OpenRewrite**: Abstract syntax tree-based code transformation
- **Maven Rewrite Plugin**: Applies recipes during build

**Output**: Modernized codebase with updated dependencies and APIs

---

### Stage 3: Run Regression Tests ✅

**Purpose**: Verify that modernization preserved all functionality.

**What happens**:
- Compiles modernized code with target Java version
- Executes complete test suite (DiffBlue + manual tests)
- Validates all tests pass
- Generates updated coverage reports
- Compares against baseline coverage

**Validation Criteria**:
- ✅ All tests must pass
- ✅ No coverage regression
- ✅ No compilation errors

**Output**: Confidence that business logic remains intact

---

### Stage 4: Apply LLM Style Guide ✨

**Purpose**: Apply modern Java patterns and enforce coding standards using AI.

**What happens**:
- Loads Java style guide (`style_guide.txt`)
- Uses Claude Sonnet 4 with prompt caching for efficiency
- Applies style rules to all source files (skips tests)
- Enforces naming conventions, documentation, and best practices
- Regenerates tests to match any method signature changes

**Style Guide Rules**:
- Modern naming conventions (camelCase, CONSTANTS)
- Javadoc for all public classes/methods
- Try-with-resources for resource management
- StringBuilder for string concatenation in loops
- Modern Java features appropriate for target version

**Key Technologies**:
- **Claude AI (Sonnet 4)**: Advanced code understanding and generation
- **Prompt Caching**: 90% cost savings on repeated style guide context
- **Python SDK**: Orchestrates API calls and file processing

**Output**: Clean, modern, standardized codebase

---

### Stage 5: Final Validation & PR Creation 🎯

**Purpose**: Perform final quality checks and create a reviewable pull request.

**What happens**:
- Runs complete test suite one final time
- Generates comprehensive coverage reports
- Uploads artifacts (coverage XML, HTML reports)
- Creates detailed pull request in submodule repository
- Includes full pipeline summary and stage results

**PR Includes**:
- Pipeline configuration and run link
- Summary of all stages completed
- OpenRewrite recipes applied
- Test results and coverage metrics
- Next steps for reviewers

**Output**: Production-ready pull request for human review

## Demo Project

The repository includes a sample Spring Boot Java 8 API as a submodule to demonstrate the pipeline:

- **Controllers**: Authors, Books, OldJava
- **Services**: Business logic layer
- **Repositories**: JPA data persistence
- **Database**: PostgreSQL (drivers tested)
- **Build Tool**: Maven
- **Size**: ~20 source classes with intentionally deprecated patterns

This demo showcases the pipeline's ability to handle:
- Deprecated Java 8 APIs (e.g., `Date`, `Vector`)
- Outdated Spring Boot versions
- Legacy Lombok patterns
- Missing test coverage

**Typical Coverage Results**: DiffBlue generates approximately 79-80% line coverage on this demo project.

## Local Development Scripts

### DiffBlue Test Generation

```bash
# Dry run - check environment setup
bash scripts/run_diffblue.sh --working-dir path/to/project

# Generate tests and commit
bash scripts/run_diffblue.sh --working-dir path/to/project --commit
```

**Requirements**:
- Valid `DIFFBLUE_LICENSE_KEY` in environment
- Java 8, 11, 17, 20, or 21 in `JAVA_HOME`
- Maven project with `pom.xml`

### OpenRewrite Modernization

```bash
# Dry run - preview changes
bash scripts/run_openrewrite.sh --working-dir path/to/project

# Apply changes
bash scripts/run_openrewrite.sh --working-dir path/to/project --commit
```

**Note**: OpenRewrite can take 3-5 minutes for complex projects.

### Claude Style Application

```bash
# Apply style guide to source files
python3 .github/scripts/apply_style_guide.py \
  --dir path/to/src \
  --style-guide .github/scripts/style_guide.txt \
  --skip-tests
```

## Configuration

### Customizing OpenRewrite Recipes

Create a `rewrite.yml` in your project root:

```yaml
---
type: specs.openrewrite.org/v1beta/recipe
name: com.yourcompany.CustomMigration
displayName: Custom Java Migration
recipeList:
   - org.openrewrite.java.migrate.UpgradeToJava21
   - org.openrewrite.java.spring.boot3.UpgradeSpringBoot_3_3
   # Add custom recipes here
```

### Customizing Style Guide

Edit `.github/scripts/style_guide.txt` to add or modify rules:

```
11. Custom Rule:
    - Use Optional<T> instead of null returns
    - Prefer Stream API for collection operations
```

### Workflow Customization

Modify `.github/workflows/java-modernization-pipeline.yml`:

```yaml
env:
   JVM_ARGS: -Xmx4096m  # Increase for larger projects
   WORKING_DIR: ./your-submodule-path
```

## Troubleshooting

### DiffBlue Issues

**Problem**: `Invalid license key`
```bash
# Verify key is set correctly
echo $DIFFBLUE_LICENSE_KEY
# Re-activate
dcover activate $DIFFBLUE_LICENSE_KEY
```

**Problem**: `Unsupported Java version`
```bash
# Check JAVA_HOME
java -version
# Must be 8, 11, 17, 20, or 21
```

### OpenRewrite Issues

**Problem**: `Recipe not found`
- Verify recipe coordinates in `-Drewrite.recipeArtifactCoordinates`
- Check recipe name spelling

**Problem**: Takes too long (>5 minutes)
- Normal for large projects
- Monitor logs for progress
- Increase JVM memory: `-Xmx6144m`

### Claude API Issues

**Problem**: `Rate limit exceeded`
- Prompt caching reduces costs by 90%
- Add delays between API calls if needed
- Check your Anthropic account limits

**Problem**: `API key not found`
```bash
# Verify key is set
echo $ANTHROPIC_API_KEY
# Should start with 'sk-ant-'
```

## Best Practices

### For Production Use

1. **Test in Isolation First**: Run pipeline on a feature branch
2. **Review Generated Tests**: Ensure DiffBlue tests are meaningful
3. **Incremental Rollout**: Modernize smaller services first
4. **Monitor After Merge**: Watch for runtime issues post-deployment
5. **Keep Style Guide Updated**: Evolve rules based on team feedback

### Performance Optimization

- **Prompt Caching**: Claude API caches style guide (90% savings)
- **Parallel Execution**: GitHub Actions stages run in parallel where possible
- **Maven Caching**: Dependencies cached between workflow runs
- **Artifact Reuse**: DiffBlue CLI installed once per runner

## Contributing

Contributions welcome! Areas for improvement:

- Additional OpenRewrite recipes for common frameworks
- Enhanced style guide rules
- Support for Gradle projects
- Multi-module project support
- Integration with additional testing frameworks

## License

This project is provided as-is for demonstration purposes. Individual tools have their own licenses:
- **DiffBlue Cover**: Commercial license required
- **OpenRewrite**: Apache 2.0
- **Claude API**: Subject to Anthropic terms of service

## Credits

- **OpenRewrite**: [openrewrite.org](https://docs.openrewrite.org/)
- **DiffBlue**: [diffblue.com](https://www.diffblue.com/)
- **Anthropic Claude**: [anthropic.com](https://www.anthropic.com/)

## Support

For issues:
1. Check the [Troubleshooting](#troubleshooting) section
2. Review GitHub Actions logs for detailed error messages
3. Open an issue with pipeline run ID and error details

---

**Built with ❤️ using AI-powered automation**