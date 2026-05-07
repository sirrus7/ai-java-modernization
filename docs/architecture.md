# Architecture Diagrams

This page documents the `ai-java-modernization` CI/CD pipeline through five diagrams.
Diagrams are rendered from Mermaid source in `scripts/diagrams/` using `beautiful-mermaid` (Tokyo Night theme).
To regenerate after edits: `npm run diagrams`.

---

## 1. System Overview

> **Audience:** All

End-to-end pipeline at a glance: a developer triggers `workflow_dispatch` with `java_target_version`, `submodule_branch`, and `create_submodule_pr` parameters, which runs 5 sequential GitHub Actions stages consuming external tools (Diffblue Agents, Claude Code, OpenRewrite, Claude API), and produces a modernized pull request and test report artifacts.

![System Overview](diagrams/01-system-overview.svg)

---

## 2. Pipeline Stages Flow

> **Audience:** Developers

Detailed view of all 5 pipeline stages showing individual steps, tool invocations, and conditionals — including the `java_target_version` branch in Stage 2 that selects the appropriate OpenRewrite recipes and Spring Boot target.

![Pipeline Stages Flow](diagrams/02-pipeline-stages.svg)

---

## 3. Tool & Integration Map

> **Audience:** External viewers / Portfolio

All tools and services used by the pipeline, their static relationships, required secrets, and what they produce. Grouped into logical clusters (orchestration, AI tools, build/test, secrets, outputs) — no time ordering, this is an inventory and dependency map.

![Tool & Integration Map](diagrams/03-tool-ecosystem.svg)

---

## 4. Artifact & Data Flow

> **Audience:** Developers

Tracks what gets created, transformed, and consumed at each stage: Java 8 source files, generated regression tests, modernized source, styled source, Maven test reports, and the final pull request as discrete data artifacts moving through the pipeline.

![Artifact & Data Flow](diagrams/04-artifact-flow.svg)

---

## 5. Java Version Decision Tree

> **Audience:** Developers / Leadership

The conditional branching logic driven by the `java_target_version` workflow input parameter. Shows which OpenRewrite recipes and Spring Boot version targets apply for each path (Java 11, 17, 21), and the common post-transform steps.

![Java Version Decision Tree](diagrams/05-java-version-decision.svg)
