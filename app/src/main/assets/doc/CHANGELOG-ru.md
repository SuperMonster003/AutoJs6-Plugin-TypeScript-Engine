******

### История выпусков

******

# v0.7.2

###### 2026/12/05

* `Новое` Инструкция в центре плагинов из пяти частей: начало работы, основные возможности, использование в скриптах, требования и частые вопросы
* `Исправление` Ошибка компиляции (имя не найдено) скриптов TypeScript для Rhino, использующих глобальные объекты ai, imgui, pdf, sqlite и другие; теперь эти объекты имеют тип any, без проверки типов
* `Улучшение` Ссылки на документацию AutoJs6 во встроенных TypeScript-объявлениях для скриптов Rhino и в документе о настройке теперь ведут на GitHub Pages (supermonster003.github.io/AutoJs6-Documentation)
* `Зависимость` Обновлено AutoJs6 TypeScript Declarations (@sm003/autojs6-dts) версия 2.1.3 -> 4.88.0

# v0.7.1

###### 2026/11/17

* `Улучшение` Объявления TypeScript для модуля debugging, позволяющие скриптам TypeScript вызывать debugging.waitForAttach и другие методы для ожидания отладчика (требуется AutoJs6 6.8.1 или новее, не для скриптов Node.js)
* `Улучшение` При Chrome/WebView ниже 119 скрипты TypeScript сразу завершаются понятной ошибкой с требуемой и текущей версиями WebView (раньше они завершались только по тайм-ауту и без указания причины)

# v0.7.0

###### 2026/10/13

* `Примечание` Служба разбора загружает собственную копию TypeScript при первом использовании (около 1 секунды) и освобождает её примерно через 1 минуту простоя или при нехватке памяти в системе; для TSX-проектов 3-Block Compose 1.4.0 нужен TypeScript Engine 0.7.0
* `Новое` Служба разбора TypeScript в синтаксическое дерево (org.autojs.plugin.typescript.PARSER) для плагинов, таких как дизайнер 3-Block Compose, чтобы разобрать один файл .ts / .tsx / .js: только синтаксический анализ, возвращает синтаксическое дерево с позициями в исходном тексте и синтаксические ошибки, без проверки типов и компиляции, не ожидая службу компиляции и не задерживая её

# v0.6.8

###### 2026/10/08

* `Примечание` Для compose.memo нужен соответствующий хост AutoJs6 6.8.0 / 5323; для TSX нужен TypeScript Engine 0.6.8
* `Улучшение` Объявления TypeScript / TSX и проверка аргументов для compose.memo

# v0.6.7

###### 2026/10/08

* `Примечание` Расширенным компонентам Compose UI V2 нужен AutoJs6 6.8.0 / 5322; для TSX нужен TypeScript Engine 0.6.7. Новые хосты поддерживают существующие компоненты старых рендереров V1; расширенным компонентам нужен V2
* `Улучшение` Объявления TypeScript / TSX для свойств, слотов и событий компонентов Compose UI V2

# v0.6.6

###### 2026/10/07

* `Примечание` Независимым диалогам нужны AutoJs6 6.8.0 / 5321 и Compose UI с dialog-v1; для TSX также нужен TypeScript Engine 0.6.6. Скриптам без UI требуется разрешение хоста на наложение окон
* `Улучшение` compose.dialog возвращает обновляемый и закрываемый сеанс для диалогов и модальных нижних панелей в UI и обычных скриптах

# v0.6.5

###### 2026/10/07

* `Примечание` Интеграция требует совместимый AutoJs6 6.8.0 / 5320 и сборку Compose UI с расширением AndroidView; для TSX также нужен TypeScript Engine 0.6.5. Минимум для базового V1 остается 5316
* `Улучшение` Compose UI TSX: XML-контейнеры `<compose>` и compose.attach встраивают независимые сеансы Compose в UI-страницы или прежние плавающие окна; compose.AndroidView отображает готовый Android View либо результат синхронной фабрики

# v0.6.4

###### 2026/10/05

* `Улучшение` Проекты Rhino проверяют свойства и обработчики Compose UI TSX с совместимым локальным хостом AutoJs6; прежний XML TSX остается доступным
* `Улучшение` Значки в сведениях о приложении Android используют изображения и светлый и тёмный фон Icon Studio, сохраняя прозрачные изображения центра плагинов и существующие варианты значков лаунчера

# v0.6.3

###### 2026/09/19

* `Исправление` Предупреждения чтения SDK XML v4 с AGP 9.1 и ошибочный запуск проверки выравнивания нативных библиотек APK при сборке модульных тестов JVM, устраненные общими плагинами сборки 1.8.3
* `Улучшение` Подняты compileSdk и targetSdk до 37 (Android 17); поведение плагина не зависит от нового целевого уровня

# v0.6.2

###### 2026/09/13

* `Исправление` Центр плагинов может активировать новую установку через защищенный вход; метаданные соответствуют установленному пакету
* `Исправление` Дата сборки в метаданных всегда записывается на английском независимо от языка системы
* `Улучшение` Активация из хоста, метаданные, переведенная документация и сборка подписанных APK приведены к общим правилам

# v0.6.1

###### 2026/09/12

* `Улучшение` Проверка выравнивания страниц 16 KB для 64-битных нативных библиотек при сборке, включая контракт manifest и отчеты JSON
* `Улучшение` Выбор версий инструментов сборки через общий плагин платформы Gradle, удаление локальных данных совместимости и согласование проверок сопровождения

# v0.6.0

###### 2026/08/29

* `Примечание` Компиляция проектов теперь включена для AutoJs6 6.8.0 Alpha7 (build 5253) и новее; профили Node дополнительно требуют плагин Node.js Runtime, а профили Rhino нет
* `Примечание` Компиляция и выполнение используют один exact snapshot момента запуска; bare/scoped npm packages разрешаются при компиляции и загружаются в runtime через Rhino CommonJS или плагин Node.js Runtime
* `Примечание` Для Android 7.0 / API 24 требуется Chrome/WebView 119 или новее; старые providers из поставки API 24/25 не поддерживаются и завершаются по принципу fail closed
* `Новое` Проекты Node TypeScript с compiler-backed запуском теперь компилируют созданные во время выполнения файлы `.ts/.mts/.cts` по требованию: Node передает исходник через PFD с ограничением по байтам и SHA-256, хост повторно использует resident project session, сохраняются диагностика типов и отображение стека Source Map, а выход за путь, символические ссылки и неоднозначные цели по-прежнему отклоняются
* `Новое` Добавлены dependency-layer policy revision 2 и resolver policy revision 4: архивы хоста и production Worker детерминированно отклоняют `.node`, `binding.gyp`, `gypfile` и hooks жизненного цикла установки со стабильными ошибками native/install-script и рекомендациями pure JavaScript/WASM
* `Новое` Добавлена автономная матрица приемки реальных пакетов dayjs 1.11.13, lodash 4.17.21, zod 4.1.5, uuid 13.0.0 и nanoid 5.1.5 для профилей Rhino и Node; политика resolver revision 3 теперь переходит от исполняемого JavaScript к установленным `@types`, не перекрывая встроенные декларации
* `Новое` Синхронизированы типы packages между compiler и Ace: package `types`/`typings`, TypeScript 6 `typesVersions`, вложенные imports declarations и установленные `@types` теперь входят в один frozen type layer; completion dayjs, hover и strict diagnostic TS2322 совпадают в профилях Rhino и Node
* `Новое` Одновременно включены `compilerAvailable`, `projectCompilation`, `semanticDiagnostics` и `sourceMapV3` (capability mask 15), добавлены полная компиляция TypeScript Program, структурированные diagnostics и парные внешние файлы Source Map v3
* `Новое` Добавлена публичная компиляция проектов Rhino `.ts/.tsx` с UTF-8 путями и нативным AutoJs6 TSX UI lowering; controlled tsconfig revision 3 действует для Rhino и NodeNext, предоставляет 20 boolean options и ограниченные profile параметры `target`/`lib`, сохраняя совместимость запросов Rhino revision 2
* `Новое` Добавлена публичная компиляция NodeNext revision 2 для `.mts/.cts` и project-scoped `.ts` с выводом `.mjs/.cjs/.js` согласно source kind и package type
* `Новое` Компилятор интегрирован с выполнением AutoJs6, кликабельными compile diagnostics, runtime stack mapping, многофайловыми проектами, dynamic import mapping, входами Tasker/расписания и in-memory потоком зашифрованных проектов APK Builder; пакеты содержат скомпилированные JS/maps без исходников TS
* `Новое` Declarations редактора Ace и поведение TypeScript 6.0.3 согласованы с компиляцией перед выполнением
* `Новое` Controlled tsconfig revision 4 добавляет локальные для проекта alias `baseUrl`/`paths` в Rhino и NodeNext; resolution ограничен frozen snapshot, emitted specifiers переписываются в явные runtime-relative modules, а identities revision 2/3 сохраняют точную совместимость
* `Новое` Top-level `await` включен для Node ESM проектов `.mts` и `.ts` с корневым `type: module`; controlled ES2022 конфигурация выводит `.mjs/.js` с парными Source Maps для прямого выполнения плагином Node.js Runtime
* `Новое` Добавлены контролируемые Node workspace package boundaries в `packages/<name>` и `packages/@scope/<name>`; `.ts` в одном проекте могут сочетать ESM и CommonJS по ближайшему `package.json.type`, при этом `scripts` остаются запрещены
* `Новое` Совместимые сборки Node Runtime теперь выполняют входы ESM и dynamic `import()` через нативный linker V8, сохраняя циклические зависимости, изменяемые экспорты и live bindings при реэкспорте; граф `.mts` из четырех модулей обновляется с `initial=1` до `updated=42`
* `Новое` Добавлен отдельный квотируемый read-only слой `node_modules` и разрешение bare/scoped packages, включая subpath `exports`, условия `types`/`import`/`require`, fallback `types`/`typings`/`module`/`main`/`index` и полный Program-тест dayjs + zod; тот же exact слой теперь поступает в runtime, где Rhino выбирает CommonJS/JSON `require` entry и возвращает стабильные ошибки для ESM-only, а Node выполняет ESM/CJS/dual packages через private workspace overlay без обратной записи зависимостей
* `Улучшение` Добавлена opt-in revision 1 проектной сессии: идентификаторы, производные сервисом для каждой пары caller/project, сохраняют ограниченный Worker realm и повторно используют SourceFile с версией по digest, incremental builder и неизменившиеся outputs; legacy-запросы остаются полностью холодными, а при давлении на память все сессии сбрасываются
* `Улучшение` Добавлено детерминированное повторное использование cache между запусками; измеренные hits занимают 18-63 ms, а bounded input batching снизил ingress cost на 40%-57% на наблюдаемых устройствах
* `Улучшение` Обычные лимиты вывода увеличены до 512 artifacts, 16 MiB на JavaScript или map и 64 MiB суммарно, а ordinary caller input переведен на revision 3 с 4096 files, 8 MiB на file и 64 MiB суммарно; встроенные declarations не расходуют caller quota, а hosts revision 2 сохраняют совместимый путь 512 files / 8 MiB
* `Улучшение` Cold project ingress дополнительно сокращен batching до шести промежуточных frames при лимите в четыре payload chunks; фиксированный fixture из 109 files уменьшился с 97 до 68 envelopes, а median compiler и ingress улучшилась на четырех сочетаниях Android/WebView

# v0.5.0

###### 2026/07/27

* `Примечание` Все выходные проверки R1 теперь завершены, включая runtime-матрицу modern-provider Chrome 119 на API 24/25; `compilerAvailable=false` остается авторитетным состоянием, поскольку production-компиляция проектов относится к R2
* `Исправление` При service destruction WebView, Worker, MessagePort, ServiceWorker client, pending requests и Handler callbacks освобождаются до публикации close report и пробуждения waiters; также устранена гонка между deadline и terminal publication
* `Исправление` Наблюдение за `/proc` и FD привязано к `(pid,starttime)`, недоступный или частичный вывод shell приводит к fail closed, а при process exit polling исключена гонка UiAutomation finish
* `Улучшение` На каждом устройстве Android 12 и Android 13 проверены 10 cold compiler processes и 100 hot prewarms; FD compiler service точно возвращаются к baseline без сохраненных staging archives
* `Улучшение` На API 33 с WebView 109 пройдены состояния none, Node-only, Ace-only и Node+Ace; статическая проверка запрещает production source, manifest и direct dependencies обнаруживать Node/Ace или зависеть от них

# v0.4.0

###### 2026/07/27

* `Примечание` `compilerAvailable=false` остается авторитетным состоянием в v0.4.0: API 24 проходит только проверки Bundle/FD transport, поскольку старый WebView не может разобрать исходный JavaScript compiler TypeScript 6.0.3; матрица modern-provider для API 24/25 остается незавершенной
* `Исправление` FD в raw Bundle transport отклоняются до deserialization, а их transport copies освобождаются в путях отказа prewarm, compilation и cancellation
* `Исправление` Строковые массивы в Bundle metadata ограничены фактическим runtime type `String[]`, а top-level null values, Parcelable arrays, Binder, Serializable и nested Bundle отклоняются
* `Исправление` Выполнение timeout recovery объединяется по epoch, чтобы stale recovery не мог уничтожить replacement session; детерминированная проверка двух последовательных timeout по 1 ms подтверждает восстановление queued probe
* `Улучшение` На Android 12 и Android 13 пройдены проверки реального завершения WebView renderer: первое завершение получает ровно один retry, второе завершается предсказуемой ошибкой, а следующий обычный probe восстанавливается
* `Улучшение` Distribution/declarations fingerprints стабильны после 10 перезапусков процесса `:typescript_compiler` на каждом устройстве Android 12 и Android 13; API 24 отдельно прошел шесть проверок Bundle/FD transport

# v0.3.0

###### 2026/07/27

* `Примечание` `compilerAvailable=false` остается авторитетным состоянием в v0.3.0: prewarm R1 выполняет только golden probe ограниченного compiler host; компиляция проектов недоступна до R2
* `Новое` Реализован WebView/Worker compiler host в выделенном процессе `:typescript_compiler` с приватным HTTPS asset origin, точным allowlist ресурсов, WebMessagePort и ограниченными возможностями network, file, content, storage и window
* `Новое` Prewarm R1 загружает реальный runtime TypeScript 6.0.3 и проверяет runtime version, enum emit, структурированный синтаксический diagnostic, Source Map v3, фиксированные fingerprints вывода и отсутствие inline source content
* `Улучшение` На каждом устройстве Android 12 и Android 13 выполнено 100 hot probes и проверено восстановление через перестроение Worker после timeout, а отдельный helper на Android 13 проверил minified release при сохранении всех возможностей компиляции проектов в состоянии false
* `Зависимость` Добавлен AndroidX WebKit версии 1.14.0

# v0.2.0

###### 2026/07/27

* `Примечание` `compilerAvailable=false` остается авторитетным состоянием в v0.2.0: R1 только подготавливает и проверяет compiler distribution и IPC/FD transport; компиляция проектов недоступна до R2
* `Новое` Реализован воспроизводимый pipeline официального дистрибутива TypeScript 6.0.3 с проверкой SHA-1, SHA-256 и SRI SHA-512, безопасным извлечением строгого allowlist для tar entries и генерацией canonical `distribution.json`, а также fingerprints для compiler, standard libraries, generator и всего дистрибутива
* `Новое` Усилены проверки содержимого debug/release APK: фактически упакованные bytes повторно проверяются по `distribution.json`, допускается ровно один allowlisted `lib/typescript.js`, а declarations, license и third-party notice проверяются на полноту
* `Новое` Инструментальные тесты охватывают обнаружение и возможности реальной удаленной Binder-службы `:typescript_compiler`, а также синхронный отказ R0; подтверждено, что принадлежащие вызывающей стороне FD остаются действительными после отказа, а недопустимые или общие дескрипторы не вызывают callback в пределах короткого ограниченного окна наблюдения
* `Зависимость` Добавлен AndroidX Test Runner версии 1.7.0
* `Зависимость` Добавлен AndroidX Test JUnit Extension версии 1.3.0

# v0.1.0

###### 2026/07/27

* `Примечание` `compilerAvailable=false` означает, что R0 предоставляет только обнаружение плагина и предварительный контракт компиляции; компиляция и выполнение TypeScript пока недоступны
* `Новое` Создан независимый проект плагина фронтенда компилятора TypeScript для AutoJs6, точно закреплена версия TypeScript 6.0.3 и сохранено отсутствие зависимостей от плагина Node.js Runtime
* `Новое` Добавлены обнаружение плагина и согласование возможностей компилятора через службы `org.autojs.plugin.INFO` и `org.autojs.plugin.typescript.COMPILER`, защищенные разрешением `org.autojs.permission.PLUGIN`
* `Новое` Служба компилятора работает в выделенном процессе `:typescript_compiler`, а предварительный Binder envelope передает небольшие метаданные `Bundle` и входные/выходные архивы через `ParcelFileDescriptor`
* `Новое` Добавлены автоматические проверки R0 для контракта API, допуска/отклонения, блокировки дистрибутива компилятора, независимости от Node Runtime, Lint и содержимого универсального APK
