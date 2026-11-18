TypeScript Engine 讓 AutoJs6 運行 TypeScript: 運行 `.ts`, `.tsx`, `.mts` 或 `.cts` 文件時, 本插件用內置的 TypeScript 6.0.3 檢查並編譯源碼, 生成的 JavaScript 再交給 AutoJs6 的 Rhino 引擎或 Node.js Runtime 插件執行. 不需要手動運行 `tsc`.

### 開始使用

1. 在 AutoJs6 插件中心啟用本插件.
2. 在 AutoJs6 中新建以 `.ts` 結尾的文件, 寫入 TypeScript 代碼, 示例見下文.
3. 照常運行該文件. 編譯通過後腳本由 Rhino 引擎執行; 編譯出錯時顯示帶文件位置的診斷, 不會執行舊的結果.

### 主要功能

- **類型檢查**: 編譯時報告類型與語法錯誤, 有錯誤時不執行腳本.
- **Rhino 與 Node.js**: 普通腳本與項目由 AutoJs6 的 Rhino 引擎執行; 聲明 `"type": "node"` 的項目交給 Node.js Runtime 插件執行, 支援 ES module 與頂層 `await`.
- **TSX 界面**: Rhino 項目可以用 `.tsx` 文件編寫 AutoJs6 界面 (文件首行寫 `"ui";`).
- **定位到源碼**: 編譯診斷與運行時的異常堆疊都指向 TypeScript 源碼的位置, 而不是生成的 JavaScript.
- **項目配置**: 項目根目錄的 `tsconfig.json` 可以設置 `strict`, `target`, `paths` 等編譯選項.

### 在腳本中使用

一個最小的腳本, 例如 `hello.ts`:

```ts
const message: string = "Hello from TypeScript";

console.log(message);
toast(message);
```

多文件項目在 `project.json` 中把入口指向 `.ts` 文件; 加上 `"type": "node"` 則改由 Node.js Runtime 插件執行:

```json
{
  "name": "hello-rhino",
  "main": "main.ts"
}
```

- Rhino 腳本以 ES2018 為編譯目標, `class` 與 async 函數原樣輸出, 運行需要 AutoJs6 6.8.0 或更高版本.
- `tsconfig.json` 中不要設置 `module`, `moduleResolution`, `outDir`, `sourceMap`, `noEmit` 與 `types`, 這些由本插件管理.
- Node.js 項目不支援 `.tsx`; 需要原生編譯的 npm 套件 (addon) 與帶安裝腳本的 npm 套件不受支援.
- 每次編譯預設最長 30 秒.

### 運行要求

- Android 7.0 或更高版本, AutoJs6 6.8.0 或更高版本.
- Chrome 或 Android System WebView 119 或更高版本, 編譯器在 WebView 中運行.
- 運行 Node.js 項目時需要 Node.js Runtime 插件; Rhino 腳本不需要.
- AutoJs6 與本插件須使用相同的簽名.

### 常見問題

**運行時提示 `ERR_AUTOJS6_TYPESCRIPT_COMPILER_UNAVAILABLE`**

編譯器沒能啟動, 最常見的原因是 WebView 版本低於 119, 此時控制台會寫明所需與當前的版本. 請在應用商店更新 Android System WebView 或 Chrome 後重試.

**運行時提示 `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_DIAGNOSTICS`**

源碼有類型或語法錯誤, 本次沒有執行. 按診斷中的文件名, 行列與 TS 編號修復後重新運行.

**運行時提示 `ERR_AUTOJS6_TYPESCRIPT_COMPILER_REQUIRED`**

AutoJs6 沒有拿到編譯結果: 本插件沒有安裝, 沒有啟用, 或與 AutoJs6 版本不匹配. 請在插件中心啟用本插件, 並確認兩者來自同一發佈來源.

**運行時提示 `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_TIMEOUT`**

編譯超過了時限 (預設 30 秒). 請檢查是否有過於複雜的類型, 或減少項目中參與編譯的文件.

項目類型, 配置與錯誤碼的完整說明見 [快速上手 (簡體中文)](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/QUICK_START.md) 與 [錯誤碼目錄 (簡體中文)](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/ERRORS.md), 其他信息見 [項目主頁](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine).
