# Third-party notices

R1 从经过 SHA-1, SHA-256 和 SRI SHA-512 验证的官方 npm tarball 生成
`typescript@6.0.3` compiler distribution. 构建从上游发行包原样保留:

- `LICENSE.txt`.
- `ThirdPartyNoticeText.txt`.

生成目录和 APK 校验在上述文件缺失或内容摘要不一致时必须失败. 完整上游文本
位于 APK 的 `assets/typescript/6.0.3/` 目录.

Rhino 声明投影公开的 `@sm003/autojs6-dts@4.88.0` (MPL-2.0), tarball 来源及完整
摘要由 `r2-declarations.lock.json` 锁定. 投影包含该包 `declarations/autojs6/` 下的
52 个声明模块 (含 Compose 与 AutoJs6 6.8.1 的 `debugging` / `$debugging`), Compose 的
JSX 映射取自同一包 `aj6-jsx-element-extension.d.ts` 中的三个 Compose 区段, 内容与原作者
说明原样保留. 0.7.2 起仓库不再附带本地补充声明, 全部 Rhino 声明都来自这个 npm 包.

APK 的 `assets/r2-declarations/v2/licenses/rhino/MPL-2.0.txt` 提供许可证正文,
`assets/r2-declarations/v2/notices/rhino-source.txt` 列明 tarball 的来源与摘要.
所有实际声明及说明文件都由 distribution manifest 的完整清单和摘要校验.
