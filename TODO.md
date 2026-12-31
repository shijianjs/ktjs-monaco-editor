# TODO

## ktjs-monaco-editor: wrap `monaco-editor` 0.58.0 for Kotlin/JS

Task goal: a published Kotlin/JS wrapper for the `monaco-editor` npm package, with a bilingual demo,
a bilingual documentation site that links to the demo and the API reference, GitHub Pages serving
all three, and CI green.

- Total: 461
- Done: 456
- Excluded: 5
- Pending: 0

The count is the upstream declarations in `editor.api.d.ts` — one entry per interface, class, enum,
type alias, function and constant. Detailed list, per-namespace breakdown and the exclusion reasons:
[coverage.md](docs/development/coverage.md).

### Current tasks

- [x] Declarations generated from `editor.api.d.ts` (`scripts/generate-api.py`)
- [x] Value classes bound to the module exports, with construction factories
- [ ] Chromium test suite for the wrapper (10 cases; `jsBrowserTest` is disabled because Kotlin's test bundle cannot load monaco's CSS rules — the demo's Playwright suite covers the editor end to end)
- [x] Demo page with a language switch, and its Playwright suite
- [x] Documentation site in English and Chinese, linking to the demo and `/api/`
- [x] GitHub Pages enabled (source: GitHub Actions); first deployment verified at `/`, `/zh-Hans/`,
      `/demo/` and `/api/`
- [x] CI green on `main` (Linux, official npm registry): build, Pages assembly, demo end-to-end
      suite, and the generated-declaration check
- [x] Release `0.58.0-kt.1` registered with the Maven Central hub as `release-1`; waiting for the
      hub's manual `upload=true` run

### Constraints worth remembering

- Generated files are never edited; re-run `scripts/generate-api.py` instead. CI regenerates them and
  fails on any diff, so an upstream bump only lands together with its regenerated declarations.
- The demo and the docs are the consumer's reference: anything a consumer must do (bundler rules,
  worker URL) is documented, not hidden inside the wrapper.
- A declaration counts as done only when the generator writes it **and** the module compiles; a
  browser case per declaration is not required, and coverage.md says so explicitly.
- No local npm mirror appears in the committed lock file.
- Decisions behind the shapes: [technical-decisions.md](docs/development/technical-decisions.md).
