******

### Release History

******

# v0.7.2

###### 2026/12/03

* `Feature` Instructions in Plugin Center, in five parts: getting started, main features, using it in scripts, requirements and FAQ
* `Fix` Rhino TypeScript scripts failing to compile (cannot find name) when they use globals such as ai, imgui, pdf and sqlite; these globals are now typed as any, without type checking
* `Improvement` Links to the AutoJs6 documentation in the built-in TypeScript declarations for Rhino scripts and in the configuration document now point to GitHub Pages (supermonster003.github.io/AutoJs6-Documentation)
* `Dependency` Upgraded AutoJs6 TypeScript Declarations (@sm003/autojs6-dts) version 2.1.3 -> 4.88.0

# v0.7.1

###### 2026/11/17

* `Improvement` TypeScript declarations for the debugging module, letting TypeScript scripts call debugging.waitForAttach and other methods to wait for a debugger (requires AutoJs6 6.8.1 or later, not for Node.js scripts)
* `Improvement` Clear error when Chrome/WebView is below 119: TypeScript scripts fail at once, naming the required and the current WebView version (before, they failed only after a timeout, without the cause)

# v0.7.0

###### 2026/10/13

* `Hint` The parsing service loads its own copy of TypeScript on first use (about 1 second) and releases it after about 1 minute idle or when the system is low on memory; 3-Block Compose 1.4.0 TSX projects require TypeScript Engine 0.7.0
* `Feature` TypeScript syntax tree parsing service (org.autojs.plugin.typescript.PARSER) for plugins such as the 3-Block Compose designer to parse a single .ts / .tsx / .js file: syntax analysis only, returning the syntax tree with source positions and the syntax errors, without type checking or compilation, and never queuing behind or ahead of the compiler service

# v0.6.8

###### 2026/10/08

* `Hint` compose.memo requires the matching AutoJs6 6.8.0 / 5323 host; companion TSX support requires TypeScript Engine 0.6.8
* `Improvement` TypeScript / TSX declarations and argument checks for compose.memo

# v0.6.7

###### 2026/10/08

* `Hint` The extended Compose UI V2 components require the matching AutoJs6 6.8.0 / 5322 host; companion TSX support requires TypeScript Engine 0.6.7. New hosts still support existing components in older V1 renderers; extended components require a V2 renderer
* `Improvement` TypeScript / TSX properties, slots and event declarations for Compose UI V2 components

# v0.6.6

###### 2026/10/07

* `Hint` Independent dialogs require AutoJs6 6.8.0 / 5321 and Compose UI with dialog-v1 support; TSX also requires TypeScript Engine 0.6.6. Non-UI scripts need the host overlay permission
* `Improvement` compose.dialog returns an updatable, closable session for dialogs and modal bottom sheets in UI or ordinary scripts

# v0.6.5

###### 2026/10/07

* `Hint` Interop requires the matching AutoJs6 6.8.0 / 5320 host and a Compose UI build with the AndroidView extension; TSX also requires TypeScript Engine 0.6.5. Basic V1 rendering keeps the 5316 minimum
* `Improvement` Compose UI TSX: XML `<compose>` containers and compose.attach embed independent Compose sessions in UI pages or legacy floating windows; compose.AndroidView embeds an existing Android View or one returned by a synchronous factory

# v0.6.4

###### 2026/10/05

* `Improvement` Rhino projects recognize Compose UI TSX component properties and callbacks with the matching local AutoJs6 host; legacy XML TSX remains available
* `Improvement` Android App info icons share Icon Studio artwork and light/dark backgrounds while preserving transparent Plugin Center artwork and existing launcher choices

# v0.6.3

###### 2026/09/19

* `Fix` SDK XML v4 parsing warnings with AGP 9.1 and APK native alignment checks incorrectly triggered by JVM unit-test assembly tasks, using shared build plugins 1.8.3
* `Improvement` Raise compileSdk and targetSdk to 37 (Android 17); the plugin's behavior does not depend on the new target

# v0.6.2

###### 2026/09/13

* `Fix` The plugin center can activate a newly installed provider through a protected entry; displayed metadata follows the installed package
* `Fix` Use English build dates in plugin metadata regardless of the build machine locale
* `Improvement` Host activation, plugin metadata, localized documentation and signed release collection follow the common plugin conventions

# v0.6.1

###### 2026/09/12

* `Improvement` Build verification of 16 KB page alignment for 64-bit native libraries, including manifest contract checks and JSON reports
* `Improvement` Use the shared Gradle platform plugin to select build-tool versions, remove local compatibility data, and align maintenance checks

# v0.6.0

###### 2026/08/29

* `Hint` Project compilation is now enabled for AutoJs6 6.8.0 Alpha7 (build 5253) or later; Node profiles additionally require the Node.js Runtime plugin, while Rhino profiles do not
* `Hint` Compilation and execution use one exact startup snapshot; bare/scoped npm packages now resolve during compilation and load at runtime through Rhino CommonJS or the Node.js Runtime plugin
* `Hint` Android 7.0 / API 24 requires Chrome/WebView 119 or newer; stock old API 24/25 providers are unsupported and fail closed
* `Feature` Compiler-backed Node TypeScript projects can now compile runtime-created `.ts/.mts/.cts` files on demand: Node transfers bounded source through a byte- and SHA-256-bound PFD, the host reuses the resident project session, type diagnostics and Source Map stack mapping are preserved, and path escape, symlinks, and ambiguous targets remain denied
* `Feature` Added dependency-layer policy revision 2 and resolver policy revision 4: host archives and the production Worker deterministically reject `.node`, `binding.gyp`, `gypfile`, and install lifecycle hooks with stable native/install-script errors and pure JavaScript/WASM guidance
* `Feature` Added an offline real-package acceptance matrix for dayjs 1.11.13, lodash 4.17.21, zod 4.1.5, uuid 13.0.0, and nanoid 5.1.5 across Rhino and Node profiles; resolver policy revision 3 now falls back from runtime JavaScript to installed `@types` without overriding bundled declarations
* `Feature` Synchronized dependency package types between the compiler and Ace: package `types`/`typings`, TypeScript 6 `typesVersions`, nested declaration imports, and installed `@types` now enter one frozen type layer; dayjs completion, hover, and strict TS2322 diagnostics match across Rhino and Node profiles
* `Feature` Promoted `compilerAvailable`, `projectCompilation`, `semanticDiagnostics`, and `sourceMapV3` together (capability mask 15), with full TypeScript Program compilation, structured diagnostics, and paired external Source Map v3 output
* `Feature` Added public Rhino `.ts/.tsx` project compilation with UTF-8 paths and native AutoJs6 TSX UI lowering, and extended controlled tsconfig revision 3 to both Rhino and NodeNext with 20 boolean options plus profile-scoped `target`/`lib`; revision 2 Rhino requests remain compatible
* `Feature` Added public NodeNext revision 2 compilation for `.mts/.cts` and project-scoped `.ts`, emitting `.mjs/.cjs/.js` according to source kind and package type
* `Feature` Integrated the compiler into AutoJs6 execution, clickable compile diagnostics and runtime stack mapping, multi-file projects, dynamic import mapping, Tasker/scheduled entry points, and APK Builder's in-memory encrypted-project flow; packages contain compiled JS/maps and no TS sources
* `Feature` Aligned Ace editor declarations and TypeScript 6.0.3 behavior with execution-time compilation
* `Feature` Added controlled tsconfig revision 4 project-local `baseUrl`/`paths` aliases for Rhino and NodeNext; resolution is confined to the frozen snapshot, emitted specifiers become explicit runtime-relative modules, and revision 2/3 identities remain exactly compatible
* `Feature` Enabled top-level `await` for Node ESM `.mts` and root `type: module` `.ts` projects; controlled ES2022 settings emit `.mjs/.js` with paired Source Maps for direct execution by the Node.js Runtime plugin
* `Feature` Added controlled Node workspace package boundaries under `packages/<name>` and `packages/@scope/<name>`; the nearest `package.json.type` can mix ESM and CommonJS `.ts` in one project, while `scripts` remain forbidden
* `Feature` Compatible Node Runtime builds now execute ESM entries and dynamic `import()` through the V8 native linker, preserving cyclic dependencies, mutable exports, and re-export live bindings; a four-module `.mts` graph updates from `initial=1` to `updated=42`
* `Feature` Added a separately quotaed read-only `node_modules` dependency layer and bare/scoped package resolution, including subpath `exports`, `types`/`import`/`require` conditions, `types`/`typings`/`module`/`main`/`index` fallbacks, and full Program acceptance for dayjs plus zod; the exact layer now reaches runtime, where Rhino selects CommonJS/JSON `require` entries with stable ESM-only errors and Node executes ESM/CJS/dual packages through a private workspace overlay that never writes dependencies back
* `Improvement` Added opt-in project-session revision 1: service-derived per-caller/project identities retain a bounded Worker realm and reuse digest-versioned SourceFiles, the incremental builder, and unchanged outputs across runs; legacy requests remain fully cold and memory pressure drops every session
* `Improvement` Added deterministic cross-execution cache reuse; measured hits complete in 18-63 ms, and bounded input batching reduced ingress cost by 40%-57% on observed devices
* `Improvement` Raised ordinary output limits to 512 artifacts, 16 MiB per JavaScript or map, and 64 MiB aggregate, and promoted ordinary caller input to revision 3 with 4096 files, 8 MiB per file, and 64 MiB aggregate; built-in declarations remain outside caller quota and revision 2 hosts retain their 512-file/8 MiB compatibility path
* `Improvement` Further reduced cold project ingress by batching up to six middle frames while retaining a four-payload-chunk ceiling; the fixed 109-file fixture fell from 97 to 68 envelopes and both compiler and ingress medians improved across four Android/WebView combinations

# v0.5.0

###### 2026/07/27

* `Hint` All R1 exit gates are now complete, including the API 24/25 Chrome 119 modern-provider runtime matrix; `compilerAvailable=false` remains authoritative because production project compilation belongs to R2
* `Fix` Made service destruction release WebView, Worker, MessagePort, the ServiceWorker client, pending requests, and Handler callbacks before publishing the close report and waking waiters; also removed the race between the deadline and terminal publication
* `Fix` Bound `/proc` and FD observation to `(pid,starttime)`, failed closed on unavailable or partial shell output, and avoided the UiAutomation finish race during process-exit polling
* `Improvement` Validated 10 cold compiler processes and 100 hot prewarms on each Android 12 and Android 13 device; compiler-service FDs return exactly to baseline without retained staging archives
* `Improvement` Passed none, Node-only, Ace-only, and Node+Ace installation states on API 33 with WebView 109; a static gate forbids production source, manifest, and direct dependencies from discovering or depending on Node/Ace

# v0.4.0

###### 2026/07/27

* `Hint` `compilerAvailable=false` remains authoritative in v0.4.0: API 24 only passes the Bundle/FD transport gates because its old WebView cannot parse the original TypeScript 6.0.3 compiler JavaScript; the API 24/25 modern-provider matrix remains pending
* `Fix` Rejected FDs in raw Bundle transport before deserialization and released their transport copies across prewarm, compilation, and cancellation rejection paths
* `Fix` Restricted Bundle metadata string arrays to the actual `String[]` runtime type and rejected top-level null values, Parcelable arrays, Binder, Serializable, and nested Bundle values
* `Fix` Coalesced timeout recovery execution by epoch so stale recovery work cannot destroy a replacement session; deterministic consecutive 1 ms timeout coverage now verifies that the queued probe recovers
* `Improvement` Passed real WebView renderer-exit gates on Android 12 and Android 13: the first exit receives exactly one retry, a second exit fails deterministically, and a subsequent ordinary probe recovers
* `Improvement` Kept distribution/declarations fingerprints stable across 10 `:typescript_compiler` process restarts on each Android 12 and Android 13 device; API 24 separately passed six Bundle/FD transport gates

# v0.3.0

###### 2026/07/27

* `Hint` `compilerAvailable=false` remains authoritative in v0.3.0: R1 prewarm only runs the restricted compiler-host golden probe; project compilation stays unavailable until R2
* `Feature` Established a WebView/Worker compiler host in the dedicated `:typescript_compiler` process with a private HTTPS asset origin, exact resource allowlist, WebMessagePort, and restricted network, file, content, storage, and window capabilities
* `Feature` Made R1 prewarm load the real TypeScript 6.0.3 runtime and verify its runtime version, enum emit, structured syntax diagnostic, Source Map v3, fixed output fingerprints, and absence of inline source content
* `Improvement` Covered 100 hot probes per Android 12 and Android 13 device plus Worker rebuild recovery after a timeout, and verified the minified release through a standalone Android 13 helper while keeping every project-compilation capability false
* `Dependency` Added AndroidX WebKit version 1.14.0

# v0.2.0

###### 2026/07/27

* `Hint` `compilerAvailable=false` remains authoritative in v0.2.0: R1 only prepares and validates the compiler distribution and IPC/FD transport; project compilation stays unavailable until R2
* `Feature` Established a reproducible official TypeScript 6.0.3 distribution pipeline that verifies SHA-1, SHA-256, and SRI SHA-512, safely extracts a strict tar entry allowlist, and emits canonical `distribution.json` plus compiler, standard-library, generator, and distribution fingerprints
* `Feature` Hardened debug/release APK content gates to rehash packaged bytes against `distribution.json`, require exactly one allowlisted `lib/typescript.js`, and verify the declarations, license, and third-party notice
* `Feature` Covered real remote `:typescript_compiler` Binder discovery/capabilities and synchronous R0 rejection with instrumentation, verifying that caller-owned FDs remain valid after rejection and that invalid or shared descriptors trigger no callback during a bounded observation window
* `Dependency` Added AndroidX Test Runner version 1.7.0
* `Dependency` Added AndroidX Test JUnit Extension version 1.3.0

# v0.1.0

###### 2026/07/27

* `Hint` `compilerAvailable=false` indicates that R0 only exposes plugin discovery and a provisional compilation contract; it cannot compile or execute TypeScript yet
* `Feature` Established the standalone AutoJs6 TypeScript compiler frontend plugin project, pinned TypeScript 6.0.3, and kept zero dependencies on the Node.js Runtime plugin
* `Feature` Provided plugin discovery and compiler capability negotiation through the `org.autojs.plugin.INFO` and `org.autojs.plugin.typescript.COMPILER` services protected by `org.autojs.permission.PLUGIN`
* `Feature` Ran the compiler service in the dedicated `:typescript_compiler` process, with a provisional Binder envelope carrying small `Bundle` metadata and input/output archives through `ParcelFileDescriptor`
* `Feature` Added R0 automated gates for the API contract, admission/rejection, compiler distribution lock, Node Runtime independence, Lint, and universal APK contents
