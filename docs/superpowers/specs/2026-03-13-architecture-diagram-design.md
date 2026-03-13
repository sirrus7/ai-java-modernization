# Architecture Diagram Suite — Design Spec

**Date:** 2026-03-13
**Project:** ai-java-modernization
**Status:** Approved

---

## Overview

A suite of 5 architecture diagrams documenting the `ai-java-modernization` CI/CD pipeline and tooling ecosystem. Diagrams are authored in Mermaid syntax, rendered to SVG via `beautiful-mermaid` (Tokyo Night theme), and embedded in the repository's documentation.

---

## Goals

- Serve multiple audiences: developers, engineering leadership, and external/portfolio viewers
- Provide a high-level hero diagram in `readme.md` and detailed diagrams in `docs/architecture.md`
- Keep diagrams version-controlled as source (`.mermaid`) with committed rendered output (`.svg`)
- Be regenerable with a single `npm run diagrams` command

## Runtime Requirements

- **Node.js:** 18+ (ESM `.mjs` required; tested on 18 LTS and 20 LTS)
- **Package:** `beautiful-mermaid` — npm package by lukilabs ([https://github.com/lukilabs/beautiful-mermaid](https://github.com/lukilabs/beautiful-mermaid))
- **Theme parameter:** `'tokyo-night'` — built-in theme name passed to `renderMermaidSVG(source, { theme: 'tokyo-night' })`
- **Lockfile:** `package-lock.json` should be committed alongside `package.json` for reproducibility
- **Version pin:** Replace `"latest"` in `package.json` with the exact version confirmed working at implementation time (e.g. `"1.0.0"`). `"latest"` is used here as a placeholder only.
- **Local only:** `npm run diagrams` is intended to be run locally. SVGs are committed to the repo. No CI automation of SVG regeneration.

---

## File Structure

```
ai-java-modernization/
├── readme.md                              ← embed Diagram 1 (hero)
├── package.json                           ← beautiful-mermaid dependency + npm script
├── docs/
│   ├── architecture.md                    ← full diagram suite with section headers
│   └── diagrams/
│       ├── 01-system-overview.svg
│       ├── 02-pipeline-stages.svg
│       ├── 03-tool-ecosystem.svg
│       ├── 04-artifact-flow.svg
│       └── 05-java-version-decision.svg
└── scripts/
    ├── diagrams/
    │   ├── 01-system-overview.mermaid
    │   ├── 02-pipeline-stages.mermaid
    │   ├── 03-tool-ecosystem.mermaid
    │   ├── 04-artifact-flow.mermaid
    │   └── 05-java-version-decision.mermaid
    └── render-diagrams.mjs
```

---

## Diagram Suite

### Diagram 1 — System Overview
**Type:** `flowchart LR`
**Location:** Embedded in `readme.md` as hero image, also in `docs/architecture.md`
**Audience:** All

Shows the end-to-end pipeline at a glance: a developer triggers `workflow_dispatch` with `java_target_version`, `submodule_branch`, and `create_submodule_pr` parameters, which runs 5 sequential GitHub Actions stages, consuming external tools (DiffBlue, OpenRewrite, Claude API, JaCoCo), and producing a modernized pull request and coverage artifacts.

**Distinguishes from Diagram 3:** Diagram 1 shows *flow and sequence* — what happens and in what order. Diagram 3 shows *static relationships* — what tools exist, which secrets they require, and what they produce, without time ordering.

```mermaid
flowchart LR
    Dev["👤 Developer"] -->|"workflow_dispatch\njava_target_version: 11/17/21\nsubmodule_branch\ncreate_submodule_pr"| GHA

    subgraph GHA["☁️ GitHub Actions · ubuntu-latest"]
        S1["🧪 Stage 1\nGenerate Baseline Tests"]
        S2["⚡ Stage 2\nApply OpenRewrite"]
        S3["✅ Stage 3\nRegression Tests"]
        S4["✨ Stage 4\nLLM Style Guide"]
        S5["🎯 Stage 5\nValidate & Create PR"]
        S1 --> S2 --> S3 --> S4 --> S5
    end

    DB["DiffBlue Cover CLI"] --> S1 & S2 & S4
    OR["OpenRewrite 5.40.0"]  --> S2
    CA["Claude API\nSonnet 4"]      --> S4
    JC["JaCoCo Coverage"]     --> S3 & S5

    S5 --> PR["🔀 Pull Request\nModernized Code"]
    S5 --> ART["📦 Coverage Reports\n(30-day retention)"]
```

---

### Diagram 2 — Pipeline Stages Flow
**Type:** `flowchart TD`
**Location:** `docs/architecture.md`
**Audience:** Developers

Detailed view of all 5 pipeline stages showing individual steps, tool invocations, conditionals (java_version branching in Stage 2), and secrets used. Captures the full logic of `java-modernization-pipeline.yml` and the `setup-modernization-env` composite action.

```mermaid
flowchart TD
    Trigger(["🚀 workflow_dispatch\njava_target_version · submodule_branch\ncreate_submodule_pr"]) --> S1

    subgraph S1["🧪 Stage 1: Generate Baseline Tests"]
        S1A["Setup Java 8\n(initial build env)"] --> S1B["Prepare POM\n(Spring Boot → 2.7.x via OpenRewrite)"]
        S1B --> S1C["Switch to target Java\n+ Install DiffBlue CLI"]
        S1C --> S1D["dcover create\n(AI test generation)"]
        S1D --> S1E["dcover coverage-reports\n~79-80% line coverage"]
    end

    subgraph S2["⚡ Stage 2: Apply OpenRewrite Modernization"]
        S2A{java_target_version?} -->|11| S2B["Java8toJava11\n+ Spring Boot 2.7"]
        S2A -->|17| S2C["UpgradeToJava17\n+ UpgradeSpringBoot_3_2"]
        S2A -->|21| S2D["UpgradeToJava21\n+ UpgradeSpringBoot_3_3"]
        S2B & S2C & S2D --> S2E["Upgrade Maven wrapper → 3.9.9\nRemove junit-platform-surefire-provider"]
        S2E --> S2F["dcover create\n(regenerate for new APIs)"]
    end

    subgraph S3["✅ Stage 3: Regression Tests"]
        S3A["mvn clean install\n(target Java version)"] --> S3B["dcover coverage-reports\nverify no regression"]
    end

    subgraph S4["✨ Stage 4: LLM Style Guide"]
        S4A["Setup Python 3.11\n+ Anthropic SDK"] --> S4B["apply_style_guide.py\n(claude-sonnet-4 + caching)"]
        S4B --> S4C["dcover create\n(unconditional regeneration\nafter style changes)"]
    end

    subgraph S5["🎯 Stage 5: Final Validation & PR"]
        S5A["mvn clean install\n(final test run)"] --> S5B["dcover coverage-reports\nXML · JSON · HTML"]
        S5B --> S5C["Upload artifacts\n(30-day retention)"]
        S5C --> S5D["gh pr create\n(if create_submodule_pr=true)"]
    end

    S1 --> S2 --> S3 --> S4 --> S5
```

---

### Diagram 3 — Tool & Integration Map
**Type:** `graph TD`
**Location:** `docs/architecture.md`
**Audience:** External viewers / portfolio

Shows all tools and services used by the pipeline, their static relationships, required secrets, and what they produce. Grouped into logical clusters: GitHub Actions orchestration, AI/automation tools, build/test infrastructure, required secrets, and outputs. No time ordering — this is an inventory and dependency map, not a flow.

**Distinguishes from Diagram 1:** Diagram 1 shows *flow and sequence*. Diagram 3 answers "what tools are involved and how do they connect?" — suitable for a portfolio reader who wants to understand the tech stack without following a flow.

```mermaid
graph TD
    subgraph GHA["GitHub Actions Orchestrator"]
        WF["java-modernization-pipeline.yml"]
        CA["setup-modernization-env\n(composite action)"]
        WF --> CA
    end

    subgraph AI["AI & Automation Tools"]
        DB["DiffBlue Cover CLI\nRL-based test generation"]
        CL["Claude API\nclaude-sonnet-4\n90% cost savings via caching"]
        OR["OpenRewrite 5.40.0\nJava migration recipes"]
    end

    subgraph Build["Build & Test"]
        MVN["Maven Wrapper 3.9.9"]
        JU["JUnit 5 (Jupiter)"]
        JC["JaCoCo\nXML · HTML · JSON"]
        MVN --> JU --> JC
    end

    subgraph Secrets["🔐 Required Secrets"]
        AK["ANTHROPIC_API_KEY"]
        DK["DIFFBLUE_ACCESS_KEY"]
        GP["GH_PAT"]
    end

    subgraph Output["Outputs"]
        PR["Pull Request\n(gh pr create)"]
        ART["Coverage Artifacts\n(actions/upload-artifact)"]
        SVG["Committed Code\n(bot commit)"]
    end

    CA --> DB
    CA --> MVN
    AK --> CL
    DK --> DB
    GP --> PR
    WF --> OR
    WF --> CL
    DB --> JC
    CL --> SVG
    OR --> SVG
    JC --> ART
    SVG --> PR
```

---

### Diagram 4 — Artifact & Data Flow
**Type:** `flowchart LR`
**Location:** `docs/architecture.md`
**Audience:** Developers

Tracks what gets created, transformed, and consumed at each stage. Shows Java source files, `*DiffBlueTest.java` generated tests, modernized source, styled source, JaCoCo report formats, and the final pull request as discrete data artifacts moving through the pipeline.

```mermaid
flowchart LR
    SRC["📁 Java 8\nSource Code"]

    subgraph S1["Stage 1"]
        GEN["DiffBlue\ngenerates tests"]
    end

    subgraph S2["Stage 2"]
        MOD["OpenRewrite\ntransforms source"]
        REG["DiffBlue\nregenerates tests"]
    end

    subgraph S3["Stage 3"]
        RUN["Maven runs\nfull test suite"]
        COV1["Baseline coverage\nreport"]
    end

    subgraph S4["Stage 4"]
        STY["Claude applies\nstyle guide"]
        RE2["DiffBlue\nregenerates (unconditional)"]
    end

    subgraph S5["Stage 5"]
        FIN["Final Maven\ntest run"]
        RPT["JaCoCo reports\nXML · HTML · JSON"]
        PRC["gh pr create"]
    end

    SRC --> S1
    S1 -->|"*DiffBlueTest.java"| S2
    SRC -->|"unchanged"| S2
    S2 -->|"modernized .java files"| S3
    S3 -->|"test results"| COV1
    S2 -->|"modernized + tests"| S4
    S4 -->|"styled source"| S5
    S5 --> RPT
    S5 --> PRC
```

---

### Diagram 5 — Java Version Decision Tree
**Type:** `flowchart TD`
**Location:** `docs/architecture.md`
**Audience:** Developers / Leadership

Captures the conditional branching logic driven by the `java_target_version` workflow input parameter. Shows which OpenRewrite recipes and Spring Boot version targets apply for each path (Java 11, 17, 21), and the common post-transform steps (Maven wrapper upgrade, provider removal).

```mermaid
flowchart TD
    IN(["java_target_version\nworkflow_dispatch input"])

    IN --> J11{{"Java 11?"}}

    J11 -->|Yes| R11["Recipe: Java8toJava11\nSpring Boot: stays 2.7.x\nJava Target: 11"]
    J11 -->|No| J17{{"Java 17?"}}

    J17 -->|Yes| R17["Recipe: UpgradeToJava17\n+ UpgradeSpringBoot_3_2\nJava Target: 17"]
    J17 -->|No| R21["Recipe: UpgradeToJava21\n+ UpgradeSpringBoot_3_3\nJava Target: 21"]

    R11 & R17 & R21 --> MW["Upgrade Maven Wrapper → 3.9.9\nRemove junit-platform-surefire-provider"]
    MW --> OUT(["Modernized pom.xml\n+ transformed source files"])

    style R11 fill:#1a1b2e,stroke:#9ece6a
    style R17 fill:#1a1b2e,stroke:#e0af68
    style R21 fill:#1a1b2e,stroke:#bb9af7
```

---

## Generation Pipeline

### `package.json` (repo root)
```json
{
  "type": "module",
  "scripts": {
    "diagrams": "node scripts/render-diagrams.mjs"
  },
  "dependencies": {
    "beautiful-mermaid": "latest"
  }
}
```

### `scripts/render-diagrams.mjs`
- Reads all `.mermaid` files from `scripts/diagrams/`
- Calls `renderMermaidSVG(source, { theme: 'tokyo-night' })` from `beautiful-mermaid`
- Writes output SVGs to `docs/diagrams/` with matching filenames (e.g., `01-system-overview.mermaid` → `01-system-overview.svg`)
- Logs progress per file
- **Error handling:** If any diagram fails to render, log the error and filename, then exit with code 1. Do not silently skip failures.
- **Path assumption:** Script uses `import.meta.url` to resolve paths relative to the script file — works correctly when run from any directory via `npm run diagrams`

### README Integration
Diagram 1 embedded in `readme.md` as a hero image:
```markdown
## Architecture

![System Overview](docs/diagrams/01-system-overview.svg)
```

### `docs/architecture.md`
Dedicated page with 5 sections (one per diagram), each with:
- `## NN. Diagram Name` heading
- `> **Audience:** ...` blockquote
- 1–2 sentence description of what the diagram shows
- Embedded SVG via `![title](diagrams/NN-name.svg)` (paths relative to `docs/`)

**Note:** SVG embeds use GitHub-relative paths and render correctly in GitHub's markdown viewer. They may not render in npm registry pages or external doc mirrors — this is accepted.

---

## `.gitignore` Additions
```
node_modules/
.superpowers/
```

---

## Non-Goals

- No CI step to auto-regenerate SVGs on push (diagrams are manually regenerated and committed)
- No interactive HTML diagrams
- No Docker containerization for the render script
- No automated diagram updates when pipeline YAML changes
- No PNG, PDF, or other export formats — SVG only
- No light/dark theme variants — Tokyo Night only
- No accessibility alt-text beyond the SVG embed filename
- No failure/rollback path diagrams — pipeline failures surface as GitHub Actions job failures (standard CI behaviour)
