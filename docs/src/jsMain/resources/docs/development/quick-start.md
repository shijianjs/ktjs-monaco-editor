---
sidebar_position: 1
title: Building and testing
---

# Building and testing

This page is for people changing the `ktjs-monaco-editor` repository. If you only consume the wrapper,
you do not need anything on this page.

## Requirements

- JDK 21 or newer; the Gradle wrapper is checked in (9.4.1).
- Node and npm are downloaded and driven by the Kotlin Gradle plugin; `kotlin.js.yarn=false` keeps npm.
- Chromium is downloaded by `./gradlew :demo:installPlaywrightBrowsers` the first time the demo e2e
  suite runs.

## Build and test

```bash
./gradlew build                       # compile, Detekt, generated-declaration check
./gradlew :demo:installPlaywrightBrowsers
./gradlew :demo:e2eTest               # Playwright end-to-end suite for the demo page
./gradlew :docs:docusaurusBuild       # documentation site
./gradlew pagesSite                   # docs at /, demo at /demo/, Dokka at /api/
```

The wrapper module's own `jsBrowserTest` is currently disabled: Kotlin's test bundle does not load
monaco's CSS rules (see `docs/development/technical-decisions.md` §8). The demo's Playwright suite
covers the wrapper end to end against the production bundle, which is also where bundling problems
(CSS, workers) show up.

## Regenerating the declarations

`scripts/generate-api.py` reads the `monaco-editor` version pinned in `package.json` and writes the
declarations and coverage report:

```bash
./gradlew :ktjs-monaco-editor:kotlinNpmInstall
python scripts/generate-api.py
python scripts/generate-api.py --coverage
./gradlew :ktjs-monaco-editor:compileKotlinJs
```

Do not edit generated files: change the generator instead. CI re-runs it and fails on a diff.
Releases run through `.github/workflows/release.yml`, which signs and packages the module and
registers it with the shared Maven Central hub.

## More development docs

`docs/development/coverage.md` and `technical-decisions.md` in the repository record the coverage
inventory and the modelling decisions.
