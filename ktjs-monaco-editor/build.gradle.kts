import org.jetbrains.kotlin.gradle.ExperimentalJsTestDsl

plugins {
    kotlin("multiplatform")
}

// Wrapper version = {upstream npm version}-kt.{revision}. See the versioning section in AGENTS.md.
@Suppress("UNCHECKED_CAST")
val npmVersions = rootProject.extra["npmVersions"] as Map<String, String>
@Suppress("UNCHECKED_CAST")
val wrapperRevisions = rootProject.extra["wrapperRevisions"] as Map<String, Int>
val upstreamVersion = npmVersions.getValue("monaco-editor")
val wrapperRevision = wrapperRevisions.getValue(project.name)
// Empty in a release build, `-SNAPSHOT` in a working tree: see the note in the root build script.
@Suppress("UNCHECKED_CAST")
val versionSuffix = rootProject.extra["versionSuffix"] as String
version = "$upstreamVersion-kt.$wrapperRevision$versionSuffix"
description = "Kotlin/JS wrapper for the monaco-editor package."

kotlin {
    js {
        useEsModules()

        compilerOptions {
            // ES2020 is the oldest target that emits a real class, which custom elements need.
            // Kotlin 2.5 added it; es5/es2015 remain the other accepted values.
            target = "es2020"
        }

        // The package needs a DOM, so the tests run in a browser instead of Node. The Playwright test
        // DSL replaces Karma, whose git dependency no longer installs under npm 11.
        browser {
            @OptIn(ExperimentalJsTestDsl::class)
            test {
                chromium()
            }
        }

        binaries.library()
    }

    compilerOptions {
        // Kotlin/JS dead-code-eliminates a library's JS output down to the `@JsExport` roots, and a
        // wrapper module has none: the whole module would compile to an empty file, so any consumer
        // that imports it at runtime gets `undefined`. Keep the public API; a consumer's bundler
        // still shakes whatever it does not use. See the DCE note in AGENTS.md.
        freeCompilerArgs.add("-Xir-dce=false")

        // `JsAny` (used wherever upstream writes `any` / `unknown`) is guarded by this opt-in; the
        // whole public surface uses it, so opting in here beats an annotation on every declaration.
        optIn.add("kotlin.js.ExperimentalWasmJsInterop")
    }

    sourceSets {
        jsMain.dependencies {
            npm("monaco-editor", upstreamVersion)

            // monaco-editor imports its stylesheets from JS, so every bundle that pulls it in needs a
            // CSS rule (see webpack.config.d/monaco-css.js).
            npmDev("css-loader", "6.11.0")
            npmDev("style-loader", "4.0.0")

            // The public surface exposes kotlin-browser types (`HTMLElement`, `TagName`), so this is
            // `api`: a consumer compiles against them through this module.
            api(libs.kotlin.browser)
        }
        jsTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}

// `monaco-editor` imports its stylesheets from JS and its icons through `url(...)`, and webpack has
// no default rule for either. `webpack.config.d/monaco-css.js` supplies them for the application
// bundles, but Kotlin does not pass that directory to the webpack bundle it builds for
// `jsBrowserTest` (it generates a config with an empty `module.rules`), so the test bundle cannot
// parse a single monaco stylesheet. Karma used to be the way around it; under npm 11 its git
// dependency no longer installs. The suite is disabled until either Kotlin passes the config
// directory to the test bundle or npm prepares git dependencies again — the demo's Playwright e2e
// still drives a real editor.
tasks.named("jsBrowserTest") {
    enabled = false
}

// The bundle task is a dependency of the test task, so it has to stop as well: a disabled task's
// dependencies still run.
tasks.matching { it.name == "prepareWebpackBundleForKotlinJsTests" }.configureEach {
    enabled = false
}
