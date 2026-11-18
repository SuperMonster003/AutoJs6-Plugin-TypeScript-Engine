TypeScript Engine 讓 AutoJs6 執行 TypeScript: 執行 `.ts`, `.tsx`, `.mts` 或 `.cts` 檔案時, 本外掛用內建的 TypeScript 6.0.3 檢查並編譯原始碼, 產生的 JavaScript 再交給 AutoJs6 的 Rhino 引擎或 Node.js Runtime 外掛執行. 不需要手動執行 `tsc`.

### 開始使用

1. 在 AutoJs6 外掛中心啟用本外掛.
2. 在 AutoJs6 中新增以 `.ts` 結尾的檔案, 寫入 TypeScript 程式碼, 範例見下文.
3. 照常執行該檔案. 編譯通過後指令碼由 Rhino 引擎執行; 編譯出錯時顯示附有檔案位置的診斷, 不會執行舊的結果.

### 主要功能

- **型別檢查**: 編譯時回報型別與語法錯誤, 有錯誤時不執行指令碼.
- **Rhino 與 Node.js**: 一般指令碼與專案由 AutoJs6 的 Rhino 引擎執行; 宣告 `"type": "node"` 的專案交給 Node.js Runtime 外掛執行, 支援 ES module 與頂層 `await`.
- **TSX 介面**: Rhino 專案可以用 `.tsx` 檔案撰寫 AutoJs6 介面 (檔案首行寫 `"ui";`).
- **定位到原始碼**: 編譯診斷與執行時的例外堆疊都指向 TypeScript 原始碼的位置, 而不是產生的 JavaScript.
- **專案設定**: 專案根目錄的 `tsconfig.json` 可以設定 `strict`, `target`, `paths` 等編譯選項.

### 在指令碼中使用

一個最小的指令碼, 例如 `hello.ts`:

```ts
const message: string = "Hello from TypeScript";

console.log(message);
toast(message);
```

多檔案專案在 `project.json` 中把進入點指向 `.ts` 檔案; 加上 `"type": "node"` 則改由 Node.js Runtime 外掛執行:

```json
{
  "name": "hello-rhino",
  "main": "main.ts"
}
```

- Rhino 指令碼以 ES2018 為編譯目標, `class` 與 async 函式原樣輸出, 執行需要 AutoJs6 6.8.0 或更高版本.
- `tsconfig.json` 中不要設定 `module`, `moduleResolution`, `outDir`, `sourceMap`, `noEmit` 與 `types`, 這些由本外掛管理.
- Node.js 專案不支援 `.tsx`; 需要原生編譯的 npm 套件 (addon) 與附有安裝指令碼的 npm 套件不受支援.
- 每次編譯預設最長 30 秒.

### 執行需求

- Android 7.0 或更高版本, AutoJs6 6.8.0 或更高版本.
- Chrome 或 Android System WebView 119 或更高版本, 編譯器在 WebView 中執行.
- 執行 Node.js 專案時需要 Node.js Runtime 外掛; Rhino 指令碼不需要.
- AutoJs6 與本外掛須使用相同的簽章.

### 常見問題

**執行時提示 `ERR_AUTOJS6_TYPESCRIPT_COMPILER_UNAVAILABLE`**

編譯器沒能啟動, 最常見的原因是 WebView 版本低於 119, 此時主控台會寫明所需與目前的版本. 請在應用程式商店更新 Android System WebView 或 Chrome 後重試.

**執行時提示 `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_DIAGNOSTICS`**

原始碼有型別或語法錯誤, 本次沒有執行. 按診斷中的檔名, 行列與 TS 編號修正後重新執行.

**執行時提示 `ERR_AUTOJS6_TYPESCRIPT_COMPILER_REQUIRED`**

AutoJs6 沒有取得編譯結果: 本外掛沒有安裝, 沒有啟用, 或與 AutoJs6 版本不相符. 請在外掛中心啟用本外掛, 並確認兩者來自同一發布來源.

**執行時提示 `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_TIMEOUT`**

編譯超過了時限 (預設 30 秒). 請檢查是否有過於複雜的型別, 或減少專案中參與編譯的檔案.

專案類型, 設定與錯誤碼的完整說明見 [快速上手 (簡體中文)](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/QUICK_START.md) 與 [錯誤碼目錄 (簡體中文)](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/ERRORS.md), 其他資訊見 [專案首頁](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine).
