******

### 发行历史

******

# v0.7.2

###### 2026/12/05

* `新增` 插件中心使用说明, 分为开始使用, 主要功能, 在脚本中使用, 运行要求与常见问题五部分
* `修复` Rhino 的 TypeScript 脚本使用 ai, imgui, pdf, sqlite 等全局对象时编译失败 (找不到名称) 的问题, 这些对象现在按 any 处理, 不做类型检查
* `优化` Rhino 脚本内置的 TypeScript 声明与配置文档中的 AutoJs6 文档链接改为 GitHub Pages 上的地址 (supermonster003.github.io/AutoJs6-Documentation)
* `依赖` 升级 AutoJs6 TypeScript 声明 (@sm003/autojs6-dts) 版本 2.1.3 -> 4.88.0

# v0.7.1

###### 2026/11/17

* `优化` debugging 模块的 TypeScript 声明, TypeScript 脚本可调用 debugging.waitForAttach 等方法等待调试器 (需要 AutoJs6 6.8.1 或更高版本, Node.js 脚本不适用)
* `优化` Chrome/WebView 低于 119 时 TypeScript 脚本立即失败并给出明确错误, 写明所需与当前的 WebView 版本 (此前要等到超时, 且错误不指明原因)

# v0.7.0

###### 2026/10/13

* `提示` 解析服务首次使用时加载一份 TypeScript (约 1 秒), 空闲约 1 分钟或系统内存紧张时释放; 3-Block Compose 1.4.0 的 TSX 工程需要 TypeScript Engine 0.7.0
* `新增` TypeScript 语法树解析服务 (org.autojs.plugin.typescript.PARSER), 供 3-Block Compose 设计器等插件解析单个 .ts / .tsx / .js 文件: 只做语法分析, 返回带源码位置的语法树与语法错误, 不做类型检查与编译, 与编译服务互不排队

# v0.6.8

###### 2026/10/08

* `提示` compose.memo 需要配套 AutoJs6 6.8.0 / 5323; TSX 配套需要 TypeScript Engine 0.6.8
* `优化` compose.memo 的 TypeScript / TSX 声明与参数检查

# v0.6.7

###### 2026/10/08

* `提示` Compose UI V2 宽集组件需要配套 AutoJs6 6.8.0 / 5322; TSX 配套需要 TypeScript Engine 0.6.7. 新宿主仍可使用旧 V1 渲染器的原有组件, 宽集组件需要 V2 渲染器
* `优化` Compose UI V2 组件的 TypeScript / TSX 属性, 插槽和事件声明

# v0.6.6

###### 2026/10/07

* `提示` 独立弹窗需要配套 AutoJs6 6.8.0 / 5321 与支持 dialog-v1 的 Compose UI; TSX 还需要 TypeScript Engine 0.6.6. 非 UI 脚本需要宿主悬浮窗权限
* `优化` compose.dialog 返回可更新和关闭的会话, 支持普通对话框与模态底部弹层, 可在 UI 或普通脚本中使用

# v0.6.5

###### 2026/10/07

* `提示` 互操作需要匹配的 AutoJs6 6.8.0 / 5320 宿主与支持 AndroidView 扩展的 Compose UI 构建; TSX 还需 TypeScript Engine 0.6.5. 基础 V1 渲染最低宿主仍为 5316
* `优化` Compose UI TSX: XML `<compose>` 容器与 compose.attach 可在 UI 页面或旧悬浮窗内嵌入独立 Compose 会话; compose.AndroidView 可承载现有 Android View 或同步工厂返回的 View

# v0.6.4

###### 2026/10/05

* `优化` Rhino 项目可检查 Compose UI TSX 组件属性与回调, 需要匹配的本地 AutoJs6 宿主; 旧 XML TSX 继续可用
* `优化` Android 系统应用信息图标与图标工作台共用图稿和亮暗底色, 保留插件中心透明图稿及现有启动器选项

# v0.6.3

###### 2026/09/19

* `修复` AGP 9.1 构建时的 SDK XML v4 解析警告, 以及 JVM 单元测试误触发 APK 原生库对齐检查的问题 (共享构建插件 1.8.3)
* `优化` compileSdk/targetSdk 升级至 37 (Android 17)

# v0.6.2

###### 2026/09/13

* `修复` 新安装插件的激活及插件信息显示问题
* `修复` 插件信息中的构建日期受构建环境语言影响, 未统一使用英文格式的问题
* `优化` 统一宿主激活流程, 插件信息及多语言文档, 并完善签名发布校验

# v0.6.1

###### 2026/09/12

* `优化` 构建阶段校验 64 位原生库的 16 KB 内存页对齐及 Manifest 配置, 并输出校验报告
* `优化` 由公共 Gradle 平台插件统一决定构建工具版本, 移除本地兼容性数据并同步维护检查

# v0.6.0

###### 2026/08/29

* `提示` 项目编译需要 AutoJs6 6.8.0 Alpha7 (构建 5253) 或更高版本, Node 模式另需 Node.js Runtime 插件, Rhino 模式无需安装
* `提示` 编译及执行共用启动时的项目快照, npm 普通包及作用域包可在编译期解析, 并通过 Rhino CommonJS 或 Node.js Runtime 加载
* `提示` Android 7.0/7.1 需要 Chrome/WebView 119 或更高版本, 系统自带的旧版 WebView 不受支持
* `新增` Node TypeScript 项目支持按需编译运行期间创建的 .ts/.mts/.cts 文件, 保留类型诊断及 Source Map 栈映射 (拒绝越界路径, 符号链接及歧义目标)
* `新增` 项目依赖层拒绝原生扩展及安装脚本, 返回明确错误并提供纯 JavaScript/WASM 替代指引
* `新增` 依赖解析支持在包未提供声明时使用已安装的 @types, 并补充 dayjs/lodash/zod/uuid/nanoid 的兼容性记录
* `新增` 编译器及 Ace 共享依赖包类型声明, 支持 types/typings/typesVersions, 嵌套声明及 @types, 保持补全与编译诊断一致
* `新增` 完整 TypeScript 项目编译, 支持结构化语法/类型诊断及外部 Source Map v3
* `新增` Rhino .ts/.tsx 项目编译, 支持 UTF-8 路径及 AutoJs6 TSX UI 转换, Rhino/NodeNext 可配置布尔选项和限定的 target/lib (兼容旧版 Rhino 请求)
* `新增` NodeNext 项目编译, 支持 .mts/.cts/.ts 并按模块类型输出 .mjs/.cjs/.js
* `新增` 宿主执行链支持多文件项目, 可点击诊断, 栈映射, 动态导入及定时/Tasker 入口, APK Builder 可打包编译后的 JS 和 Source Map (不包含 TypeScript 源码)
* `新增` Ace 编辑器的声明与 TypeScript 6.0.3 行为已和执行前编译保持一致
* `新增` Rhino/NodeNext 项目支持 baseUrl/paths 路径别名, 编译后改写为运行时相对模块路径 (仅解析项目快照内的文件)
* `新增` Node ESM 项目支持顶层 await, 输出可由 Node.js Runtime 直接执行的 JavaScript 及 Source Map
* `新增` Node 工作区支持普通包及作用域包, 按最近的 package.json 类型在项目内混用 ESM/CommonJS (不运行包脚本)
* `新增` Node ESM 入口及动态导入支持原生链接, 循环依赖, 可变导出及重导出的实时绑定
* `新增` 只读 node_modules 依赖层, 支持普通包/作用域包, 子路径导出及类型入口解析, Rhino 可运行 CommonJS/JSON, Node 可运行 ESM/CommonJS/双格式包 (Rhino 明确拒绝仅 ESM 的包)
* `优化` 可选项目会话支持跨执行复用未变化的源码及编译输出, 内存紧张时释放缓存 (旧请求仍使用冷编译)
* `优化` 跨执行复用编译缓存, 通过批量传输减少项目输入开销
* `优化` 项目输入上限提升至 4096 个文件, 单文件 8 MiB, 总计 64 MiB; 输出上限提升至 512 个文件, 单文件 16 MiB, 总计 64 MiB (内置声明不占输入配额, 兼容旧版宿主)
* `优化` 改进冷启动项目的批量传输, 减少消息数量及编译准备开销

# v0.5.0

###### 2026/07/27

* `提示` 运行时预热验证已完成, 包含 API 24/25 的 Chrome 119 环境 (compilerAvailable=false, 尚不提供项目编译)
* `修复` 服务关闭时清理未完成即通知调用方, 以及超时与执行结束通知竞争的问题
* `修复` 进程及文件描述符观测误用已退出进程信息的问题, 同时避免设备测试清理时的竞争
* `优化` 补充 Android 12/13 的冷启动及预热循环验证, 检查文件描述符及临时归档释放
* `优化` 补充独立安装及与 Node.js Runtime/Ace Editor 组合安装的兼容性检查, 保持编译插件的独立性

# v0.4.0

###### 2026/07/27

* `提示` 项目编译仍不可用 (compilerAvailable=false), Android 7 已验证数据传输, 系统旧版 WebView 无法加载 TypeScript 6.0.3, 新版 WebView 尚待验证
* `修复` 无效编译请求中的文件描述符未及时拒绝及释放的问题
* `修复` 请求元数据接受非预期类型的问题, 严格校验字符串数组并拒绝空值及不支持的对象类型
* `修复` 过期的超时恢复任务错误关闭新会话的问题
* `优化` 补充 Android 12/13 的 WebView 渲染进程退出验证, 首次失败重试一次, 再次失败后明确报错并允许后续请求恢复
* `优化` 补充编译进程反复重启及 API 24 数据传输验证, 检查编译器和声明文件的摘要一致性

# v0.3.0

###### 2026/07/27

* `提示` 仅提供受限编译器预热验证, 尚不支持项目编译 (compilerAvailable=false)
* `新增` 独立进程中的 WebView/Worker 编译环境, 使用私有资源地址并限制网络, 文件及存储访问
* `新增` TypeScript 6.0.3 编译器预热, 校验版本, 基础编译, 语法诊断及 Source Map 输出
* `优化` 补充 Android 12/13 的预热及超时恢复验证, 并检查混淆后的发行构建 (项目编译仍未开放)
* `依赖` 附加 AndroidX WebKit 版本 1.14.0

# v0.2.0

###### 2026/07/27

* `提示` 仅准备并校验编译器及进程间传输, 尚不支持项目编译 (compilerAvailable=false)
* `新增` TypeScript 6.0.3 官方发行包校验及提取流程, 核对 SHA-1/SHA-256/SRI SHA-512 并生成编译器, 标准库及分发文件的摘要清单
* `新增` 安装包内容校验, 检查编译器唯一性及声明, 许可证和第三方说明的完整性
* `新增` 远程编译服务的发现及拒绝路径检查, 验证无效请求不会破坏调用方文件描述符
* `依赖` 附加 AndroidX Test Runner 版本 1.7.0
* `依赖` 附加 AndroidX Test JUnit Extension 版本 1.3.0

# v0.1.0

###### 2026/07/27

* `提示` 仅提供插件发现及临时编译协议, 尚不能编译或执行 TypeScript (compilerAvailable=false)
* `新增` 独立 TypeScript 编译前端插件, 锁定 TypeScript 6.0.3, 不依赖 Node.js Runtime 插件
* `新增` 受插件权限保护的发现及编译能力查询服务
* `新增` 独立编译服务进程, 通过元数据及文件描述符传递输入输出
* `新增` 自动检查编译契约, 请求校验, 编译器锁定及安装包内容
