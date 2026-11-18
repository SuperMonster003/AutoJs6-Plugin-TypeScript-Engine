TypeScript Engine は AutoJs6 で TypeScript を実行できるようにします. `.ts`, `.tsx`, `.mts`, `.cts` ファイルを実行すると, 本プラグインが内蔵の TypeScript 6.0.3 でソースコードを検査してコンパイルし, 生成された JavaScript を AutoJs6 の Rhino エンジンまたは Node.js Runtime プラグインが実行します. `tsc` を自分で実行する必要はありません.

### はじめに

1. AutoJs6 のプラグインセンターで本プラグインを有効にします.
2. AutoJs6 で `.ts` で終わるファイルを新規作成し, TypeScript のコードを書きます. 例は下記を参照してください.
3. いつも通りファイルを実行します. コンパイルに成功するとスクリプトは Rhino エンジンで実行されます. コンパイルに失敗したときはファイルの位置付きの診断が表示され, 古い結果は実行されません.

### 主な機能

- **型チェック**: 型エラーと構文エラーをコンパイル時に報告し, エラーがある間はスクリプトを実行しません.
- **Rhino と Node.js**: 通常のスクリプトとプロジェクトは AutoJs6 の Rhino エンジンで実行されます. `"type": "node"` を宣言したプロジェクトは Node.js Runtime プラグインで実行され, ES module とトップレベルの `await` が使えます.
- **TSX による UI**: Rhino プロジェクトでは `.tsx` ファイルで AutoJs6 の UI を書けます (1 行目に `"ui";` を書きます).
- **ソースの位置を表示**: コンパイルの診断と実行時のスタックトレースは, 生成された JavaScript ではなく TypeScript ソースの位置を指します.
- **プロジェクトの設定**: プロジェクトのルートにある `tsconfig.json` で `strict`, `target`, `paths` などのコンパイラオプションを設定できます.

### スクリプトでの使い方

最小のスクリプトの例 (`hello.ts`):

```ts
const message: string = "Hello from TypeScript";

console.log(message);
toast(message);
```

複数ファイルのプロジェクトでは `project.json` でエントリーを `.ts` ファイルに指定します. `"type": "node"` を加えると Node.js Runtime プラグインで実行されます:

```json
{
  "name": "hello-rhino",
  "main": "main.ts"
}
```

- Rhino スクリプトは ES2018 を対象にコンパイルされ, `class` と async 関数はそのまま出力されるため, 実行には AutoJs6 6.8.0 以降が必要です.
- `tsconfig.json` で `module`, `moduleResolution`, `outDir`, `sourceMap`, `noEmit`, `types` は設定しないでください. これらは本プラグインが管理します.
- Node.js プロジェクトは `.tsx` に対応しません. ネイティブのビルドが必要な npm パッケージ (addon) とインストールスクリプトを持つ npm パッケージには対応しません.
- 1 回のコンパイルは既定で最長 30 秒です.

### 動作要件

- Android 7.0 以降, AutoJs6 6.8.0 以降.
- コンパイラは WebView で動くため, Chrome または Android System WebView 119 以降が必要です.
- Node.js プロジェクトの実行には Node.js Runtime プラグインが必要です. Rhino スクリプトには不要です.
- AutoJs6 と本プラグインは同じ署名である必要があります.

### よくある質問

**実行時に `ERR_AUTOJS6_TYPESCRIPT_COMPILER_UNAVAILABLE` と表示される**

コンパイラを起動できませんでした. 最も多い原因は WebView が 119 より古いことで, その場合はコンソールに必要なバージョンと現在のバージョンが表示されます. アプリストアで Android System WebView または Chrome を更新してから, もう一度お試しください.

**実行時に `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_DIAGNOSTICS` と表示される**

ソースコードに型または構文のエラーがあるため, 実行されませんでした. 診断に示されたファイル名, 行, 列, TS 番号をもとに修正してから, もう一度実行してください.

**実行時に `ERR_AUTOJS6_TYPESCRIPT_COMPILER_REQUIRED` と表示される**

AutoJs6 がコンパイル結果を受け取れませんでした. 本プラグインがインストールされていないか, 有効になっていないか, AutoJs6 のバージョンと合っていません. プラグインセンターで本プラグインを有効にし, 両者が同じ配布元から入手したものか確認してください.

**実行時に `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_TIMEOUT` と表示される**

コンパイルが制限時間 (既定 30 秒) を超えました. 複雑すぎる型がないか確認するか, プロジェクトでコンパイルするファイルを減らしてください.

プロジェクトの種類, 設定, エラーコードは [クイックスタート (簡体字中国語)](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/QUICK_START.md) と [エラーコード一覧 (簡体字中国語)](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/ERRORS.md) を, その他の情報は [プロジェクトページ](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine) を参照してください.
