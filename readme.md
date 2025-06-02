# Java Modernization Pipeline
This proof of concept repository demonstrates a pipeline of tools and techniques to upgrade a java 8 api to java 21.
The pipeline comprises three phases
1) Test Generation using AI
2) Upgrade dependencies, deprecated methods, and APIs using open rewrite
3) Apply modern code guidelines using a AI language model

## DIFF BLUE QUICKSTART
0. Ensure you have a diffblue product key and you've set that in your `.env.sh`
To do this, copy the `env.template.sh` template file into `.env.sh` and set the `DIFFBLUE_LICENSE_KEY` env variable to your key.
Any file with prefixed with `.env` or ending in `.env` is gitignored, but confirm that you do not commit this to source control.

1. Make the variable available to your shell environment by running `source .env.sh`
2. Check that your env is setup correctly for diffblue. You can point this script at any java project on your local machine
```bash
bash scripts/run_diffblue.sh --working-dir path/to/your/java/project/root
```

If the env setup detects issues, it will inform you. Likely culprits are an invalid java_home pointing to an unsupported java version.
Supported java versions are 8,11, 17, 20, 21

3. Generate tests and coverage, add the `--commit` flag
```bash
bash scripts/run_diffblue.sh --working-dir path/to/your/java/project/root --commit
```

## OPEN REWRITE QUICKSTART
Note: Open Rewrite takes a while to run under certain project conditions. Don't fret if you've been waiting up to five minutes
0. Ensure you are in the root of this repository
1. Grab the target project path and execute a dry run. You can point this at any maven project with a pom.xml
```bash
bash scripts/run_openrewrite.sh --working-dir $PATH/TO/YOUR/PROJECT
```
2. If the dry run executes succesfully, and you'd like to RUN the changes
```bash
bash scripts/run_openrewrite.sh --working-dir $PATH/TO/YOUR/PROJECT --commit
```
3. Evaluate the changes in git, and commit them if they look good


## API
The reference API here is completely arbitrary, and is relatively small in scope. It utilizes the Springboot framework.
It contains three controllers, Authors, Books, and OldJava. There are services backing each controller, and there are repositories which handle persisting state to a postgres database. The database is somewhat irrelevant, but the database drivers that the application uses are relevant as they can be tested. 

It utilizes maven for build tooling, but the pipeline can be adapted for Gradle as well. 
The API is implemented with about 20 source classes, and some of the classes intentionally use deprecated java 8 paradigms, APIs and methods. As well, the initial version of Springboot and Lombok are deprecated. 

## Test Generation
### Diffblue
We use a tool called diffblue to generate nearly full unit test coverage for the API, prior to modifiying or modernizing any of the source code. Diffblue is proprietary, and while not inexpensive, is powerful. It utilizes reinforcement learning trained models to generate test code which is valid, executable, and covers the code almost entirely. Under the hood, it processes the java source code and builds an abstract syntax tree to determine control flow and dependencies. 

It is capable of mocking dependencies, detecting branching code paths, and stubbing unmockable classes or functions. In our proof of concept it achieved >= 90% test coverage. 

Diffblue's CLI tool is called `dcover`
`dcover` receives a root directory and scans the rest of the project, generating test classes as it explores. 

# Upgrade
### OpenRewrite
OpenRewrite is a library designed to make deterministic changes to java projects using heuristics to match concrete rules. It does not use AI. OpenRewrite utilizes a series of recipes which are executed in serial. These recipes may be composed and layered so that changes are incremental. It is also straightforward to write a custom recipe which can be employed by open rewrite. 
OpenRewrite offers Maven and Gradle plugins, and in this proof of concept is triggered by maven's cli.  

Recipes and configuration are managed in a `rewrite.yml`. The tool also features a dryRun flag which will declare which files have been matched by upgrade rules and which recipes apply. 

Upon running the rewrite tool the recipes will be applied to the source code.

It is expected that as new repositories are encountered, recipes will have to modified or created to be compatible with the superset of repositories and projects. The goal is that the rewrite config will eventually converge upon a configuration which causes generated tests to pass, post upgrade. 

In this proof of concept, the recipe configuration was limited, and as a result executing tests post upgrade detecting 4 breaking failures caused by a change to springboot's default content response type (json to xml). It is important to note that the generated tests caught this. The mitigation is to create a new recipe or utilize an existing recipe to handle the migration to the correct decorators. 

# Code Modernization
We use a large language model (LLM) and a set of code rules to cleanup and refactor the code. In order to provide the LLM with sufficient context for refactoring an entire project, we generate an AST representation of the source code, and as the LLM modifies source code file by file we track changes to the AST and pass those to the LLM. Currently, the AST is overly simple, but it was enough to track method name changes for the scope of the code rules. 

A script handles running the AST generator and diff tracking which is a custom built java tool. It also handles loading source files, and generating the composite prompt of AST, source code, and style guide, passing this to the LLM, and storing the modified files to a temporary directory. The LLM is given instructions to return a structured response which allows the script to deterministically overwrite only source code files which have changed. The overwriting happens at the end of the moderization process. 

Tests are re-run post LLM changes, and it is notable that any changes to the source code will need to be reflected in tests. The handling of test modification should be considered thoughtfully, so that modifications to the tests do not compromise confidence in their results as indicators of success. 

# Pipeline Overview
![Pipeline Diagram](readme_resources/modernization_pipeline.drawio.png)

# Integration into CI/CD
### Iterative Development

