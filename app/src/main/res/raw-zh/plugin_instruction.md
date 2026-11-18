TypeScript Engine 让 AutoJs6 运行 TypeScript: 运行 `.ts`, `.tsx`, `.mts` 或 `.cts` 文件时, 本插件用内置的 TypeScript 6.0.3 检查并编译源码, 生成的 JavaScript 再交给 AutoJs6 的 Rhino 引擎或 Node.js Runtime 插件执行. 不需要手动运行 `tsc`.

### 开始使用

1. 在 AutoJs6 插件中心启用本插件.
2. 在 AutoJs6 中新建以 `.ts` 结尾的文件, 写入 TypeScript 代码, 示例见下文.
3. 照常运行该文件. 编译通过后脚本由 Rhino 引擎执行; 编译出错时显示带文件位置的诊断, 不会执行旧的结果.

### 主要功能

- **类型检查**: 编译时报告类型与语法错误, 有错误时不执行脚本.
- **Rhino 与 Node.js**: 普通脚本与项目由 AutoJs6 的 Rhino 引擎执行; 声明 `"type": "node"` 的项目交给 Node.js Runtime 插件执行, 支持 ES module 与顶层 `await`.
- **TSX 界面**: Rhino 项目可以用 `.tsx` 文件编写 AutoJs6 界面 (文件首行写 `"ui";`).
- **定位到源码**: 编译诊断与运行时的异常堆栈都指向 TypeScript 源码的位置, 而不是生成的 JavaScript.
- **项目配置**: 项目根目录的 `tsconfig.json` 可以设置 `strict`, `target`, `paths` 等编译选项.

### 在脚本中使用

一个最小的脚本, 例如 `hello.ts`:

```ts
const message: string = "Hello from TypeScript";

console.log(message);
toast(message);
```

多文件项目在 `project.json` 中把入口指向 `.ts` 文件; 加上 `"type": "node"` 则改由 Node.js Runtime 插件执行:

```json
{
  "name": "hello-rhino",
  "main": "main.ts"
}
```

- Rhino 脚本以 ES2018 为编译目标, `class` 与 async 函数原样输出, 运行需要 AutoJs6 6.8.0 或更高版本.
- `tsconfig.json` 中不要设置 `module`, `moduleResolution`, `outDir`, `sourceMap`, `noEmit` 与 `types`, 这些由本插件管理.
- Node.js 项目不支持 `.tsx`; 需要原生编译的 npm 包 (addon) 与带安装脚本的 npm 包不受支持.
- 每次编译默认最长 30 秒.

### 运行要求

- Android 7.0 或更高版本, AutoJs6 6.8.0 或更高版本.
- Chrome 或 Android System WebView 119 或更高版本, 编译器在 WebView 中运行.
- 运行 Node.js 项目时需要 Node.js Runtime 插件; Rhino 脚本不需要.
- AutoJs6 与本插件须使用相同的签名.

### 常见问题

**运行时提示 `ERR_AUTOJS6_TYPESCRIPT_COMPILER_UNAVAILABLE`**

编译器没能启动, 最常见的原因是 WebView 版本低于 119, 此时控制台会写明所需与当前的版本. 请在应用商店更新 Android System WebView 或 Chrome 后重试.

**运行时提示 `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_DIAGNOSTICS`**

源码有类型或语法错误, 本次没有执行. 按诊断中的文件名, 行列与 TS 编号修复后重新运行.

**运行时提示 `ERR_AUTOJS6_TYPESCRIPT_COMPILER_REQUIRED`**

AutoJs6 没有拿到编译结果: 本插件没有安装, 没有启用, 或与 AutoJs6 版本不匹配. 请在插件中心启用本插件, 并确认两者来自同一发布来源.

**运行时提示 `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_TIMEOUT`**

编译超过了时限 (默认 30 秒). 请检查是否有过于复杂的类型, 或减少项目中参与编译的文件.

项目类型, 配置与错误码的完整说明见 [快速上手](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/QUICK_START.md) 与 [错误码目录](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/ERRORS.md), 其他信息见 [项目主页](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine).
