TypeScript Engine lets AutoJs6 run TypeScript: when you run a `.ts`, `.tsx`, `.mts` or `.cts` file, this plugin checks and compiles it with the built-in TypeScript 6.0.3, and the generated JavaScript then runs on the Rhino engine of AutoJs6 or the Node.js Runtime plugin. There is no need to run `tsc` yourself.

### Getting started

1. Enable this plugin in the AutoJs6 Plugin Center.
2. Create a file ending in `.ts` in AutoJs6 and write TypeScript code in it; see the example below.
3. Run the file as usual. After a successful compilation the script runs on the Rhino engine; when compilation fails, diagnostics with file locations are shown and no old output runs.

### Main features

- **Type checking**: type and syntax errors are reported at compile time, and the script does not run while errors remain.
- **Rhino and Node.js**: plain scripts and projects run on the Rhino engine of AutoJs6; projects that declare `"type": "node"` run on the Node.js Runtime plugin, with ES modules and top-level `await`.
- **TSX UI**: Rhino projects can build AutoJs6 UIs in `.tsx` files (with `"ui";` on the first line).
- **Source locations**: compile diagnostics and runtime stack traces point to the TypeScript source, not to the generated JavaScript.
- **Project settings**: `tsconfig.json` at the project root can set compiler options such as `strict`, `target` and `paths`.

### Using it in scripts

A minimal script, for example `hello.ts`:

```ts
const message: string = "Hello from TypeScript";

console.log(message);
toast(message);
```

A multi-file project points its entry to a `.ts` file in `project.json`; adding `"type": "node"` runs it on the Node.js Runtime plugin instead:

```json
{
  "name": "hello-rhino",
  "main": "main.ts"
}
```

- Rhino scripts target ES2018, and `class` and async functions are emitted as they are, so they need AutoJs6 6.8.0 or later to run.
- Do not set `module`, `moduleResolution`, `outDir`, `sourceMap`, `noEmit` or `types` in `tsconfig.json`; this plugin manages them.
- Node.js projects do not support `.tsx`; npm packages that need native compilation (addons) or have install scripts are not supported.
- Each compilation lasts at most 30 seconds by default.

### Requirements

- Android 7.0 or later and AutoJs6 6.8.0 or later.
- Chrome or Android System WebView 119 or later, because the compiler runs in WebView.
- The Node.js Runtime plugin is needed for Node.js projects; Rhino scripts do not need it.
- AutoJs6 and this plugin must be signed with the same signature.

### FAQ

**The run reports `ERR_AUTOJS6_TYPESCRIPT_COMPILER_UNAVAILABLE`**

The compiler could not start. The most common cause is a WebView older than 119, and then the console states the required and the current versions. Update Android System WebView or Chrome from the app store and try again.

**The run reports `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_DIAGNOSTICS`**

The source has type or syntax errors, so nothing ran. Fix them using the file name, line, column and TS number in the diagnostics, then run again.

**The run reports `ERR_AUTOJS6_TYPESCRIPT_COMPILER_REQUIRED`**

AutoJs6 got no compile result: this plugin is not installed, not enabled, or does not match the AutoJs6 version. Enable this plugin in the Plugin Center and make sure both come from the same release source.

**The run reports `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_TIMEOUT`**

Compilation went over its time limit (30 seconds by default). Look for overly complex types, or reduce the files the project compiles.

See the [quick start (Simplified Chinese)](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/QUICK_START.md) and the [error code list (Simplified Chinese)](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/ERRORS.md) for project types, settings and error codes, and the [project homepage](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine) for more information.
