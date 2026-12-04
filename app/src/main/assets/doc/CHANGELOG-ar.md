******

### سجل الإصدارات

******

# v0.7.2

###### 2026/12/05

* `ميزة` تعليمات الاستخدام في مركز الإضافات في خمسة أقسام: البدء, والميزات الرئيسية, والاستخدام في السكربتات, والمتطلبات, والأسئلة الشائعة
* `إصلاح` فشل تجميع سكربتات TypeScript في Rhino (تعذر العثور على الاسم) عند استخدام كائنات عامة مثل ai و imgui و pdf و sqlite, وتعامل هذه الكائنات الآن كنوع any دون فحص الأنواع
* `تحسين` روابط وثائق AutoJs6 في تصريحات TypeScript المدمجة لسكربتات Rhino وفي مستند الإعدادات تشير الآن إلى GitHub Pages (supermonster003.github.io/AutoJs6-Documentation)
* `تبعية` ترقية AutoJs6 TypeScript Declarations (@sm003/autojs6-dts) الإصدار 2.1.3 -> 4.88.0

# v0.7.1

###### 2026/11/17

* `تحسين` تصريحات TypeScript لوحدة debugging, بحيث يمكن لسكربتات TypeScript استدعاء debugging.waitForAttach وطرق أخرى لانتظار المصحح (يتطلب AutoJs6 6.8.1 أو أحدث, ولا ينطبق على سكربتات Node.js)
* `تحسين` عندما يكون Chrome/WebView أقدم من 119, تفشل سكربتات TypeScript فورا بخطأ واضح يذكر إصدار WebView المطلوب والحالي (سابقا كانت تفشل بعد انتهاء المهلة فقط ودون ذكر السبب)

# v0.7.0

###### 2026/10/13

* `تلميح` تحمل خدمة التحليل نسختها الخاصة من TypeScript عند أول استخدام (نحو ثانية واحدة) وتحررها بعد نحو دقيقة من الخمول أو عند انخفاض ذاكرة النظام; تتطلب مشاريع TSX في 3-Block Compose 1.4.0 الإصدار TypeScript Engine 0.7.0
* `ميزة` خدمة تحليل TypeScript إلى شجرة بنية نحوية (org.autojs.plugin.typescript.PARSER) لتتمكن مكونات إضافية مثل مصمم 3-Block Compose من تحليل ملف .ts / .tsx / .js واحد: تحليل نحوي فقط يعيد شجرة البنية مع مواضع المصدر والأخطاء النحوية, دون فحص الأنواع أو الترجمة, ودون أن تنتظر خدمة الترجمة أو تؤخرها

# v0.6.8

###### 2026/10/08

* `تلميح` يتطلب compose.memo مضيف AutoJs6 6.8.0 / 5323 المطابق; ويتطلب دعم TSX محرك TypeScript Engine 0.6.8
* `تحسين` تصريحات TypeScript / TSX وفحص الوسائط لـ compose.memo

# v0.6.7

###### 2026/10/08

* `تلميح` تتطلب مكونات Compose UI V2 الموسعة AutoJs6 6.8.0 / 5322; ويتطلب TSX الإصدار TypeScript Engine 0.6.7. يدعم المضيف الجديد مكونات محركات V1 القديمة; وتتطلب المكونات الموسعة محرك V2
* `تحسين` تعريفات TypeScript / TSX لخصائص وفتحات وأحداث مكونات Compose UI V2

# v0.6.6

###### 2026/10/07

* `تلميح` تتطلب الحوارات المستقلة AutoJs6 6.8.0 / 5321 وCompose UI مع دعم dialog-v1; ويتطلب TSX أيضا TypeScript Engine 0.6.6. تحتاج النصوص غير UI إلى إذن التراكب للمضيف
* `تحسين` تعيد compose.dialog جلسة قابلة للتحديث والإغلاق للحوارات واللوحات السفلية المشروطة في نصوص UI والنصوص العادية

# v0.6.5

###### 2026/10/07

* `تلميح` يتطلب التكامل المضيف المطابق AutoJs6 6.8.0 / 5320 وبنية Compose UI تدعم امتداد AndroidView. يتطلب TSX أيضا TypeScript Engine 0.6.5. يبقى الحد الأدنى لعرض V1 الأساسي هو 5316
* `تحسين` Compose UI TSX: تدمج حاويات XML `<compose>` و compose.attach جلسات Compose مستقلة في صفحات UI أو النوافذ العائمة الحالية. يعرض compose.AndroidView عنصرا جاهزا من Android View أو عنصرا تعيده دالة إنشاء متزامنة

# v0.6.4

###### 2026/10/05

* `تحسين` تتحقق مشاريع Rhino من خصائص واستدعاءات Compose UI TSX مع مضيف AutoJs6 المحلي المطابق. يظل XML TSX القديم متاحا
* `تحسين` تستخدم أيقونات معلومات التطبيق في Android صور Icon Studio وخلفياته الفاتحة والداكنة مع الحفاظ على الصور الشفافة في مركز الملحقات وخيارات المشغل الحالية

# v0.6.3

###### 2026/09/19

* `إصلاح` تحذيرات قراءة SDK XML v4 مع AGP 9.1 وتشغيل فحص محاذاة مكتبات APK الأصلية خطأ عند تجميع اختبارات JVM, باستخدام إضافات البناء المشتركة 1.8.3
* `تحسين` رفع compileSdk و targetSdk إلى 37 (Android 17)؛ لا يعتمد سلوك المكون الإضافي على الهدف الجديد

# v0.6.2

###### 2026/09/13

* `إصلاح` يمكن لمركز الإضافات تنشيط المزود المثبت حديثا عبر مدخل محمي; تطابق البيانات المعروضة الحزمة المثبتة
* `إصلاح` استخدام تواريخ بناء باللغة الإنجليزية في بيانات المكون بغض النظر عن لغة جهاز البناء
* `تحسين` توحيد تنشيط المضيف وبيانات الإضافة والوثائق المترجمة وتجميع إصدارات APK الموقعة وفق قواعد الإضافات المشتركة

# v0.6.1

###### 2026/09/12

* `تحسين` التحقق أثناء البناء من محاذاة صفحات 16 KB للمكتبات الأصلية ذات 64 بت, مع فحص عقد manifest وتقارير JSON
* `تحسين` استخدام إضافة منصة Gradle المشتركة لاختيار إصدارات أدوات البناء, وإزالة بيانات التوافق المحلية وتوحيد فحوصات الصيانة

# v0.6.0

###### 2026/08/29

* `تلميح` اصبح تجميع المشاريع مفعلا في AutoJs6 6.8.0 Alpha7 (build 5253) او احدث; وتتطلب ملفات Node ايضا plugin من Node.js Runtime بينما لا تتطلبه ملفات Rhino
* `تلميح` يستخدم التجميع والتنفيذ exact snapshot واحدة عند البدء; يتم حل bare/scoped npm packages اثناء التجميع وتحميلها وقت التشغيل عبر Rhino CommonJS او ملحق Node.js Runtime
* `تلميح` يتطلب Android 7.0 / API 24 متصفح Chrome/WebView 119 او احدث; موفرو API 24/25 القدامى المرفقون مع النظام غير مدعومين ويفشلون بشكل مغلق
* `ميزة` تدعم مشاريع Node TypeScript المدعومة بالمترجم الآن ترجمة ملفات `.ts/.mts/.cts` التي تنشأ أثناء التشغيل عند الطلب: ينقل Node المصدر عبر PFD محدود وSHA-256 إلى المضيف, ويعيد استخدام جلسة المشروع المقيمة, ويحافظ على تشخيصات الأنواع وخرائط Source Map, مع استمرار رفض هروب المسار والروابط الرمزية والأهداف الملتبسة
* `ميزة` أضيفت dependency-layer policy revision 2 وresolver policy revision 4: ترفض أرشيفات المضيف وproduction Worker بشكل حتمي `.node` و`binding.gyp` و`gypfile` وخطافات دورة حياة التثبيت مع أخطاء native/install-script مستقرة وإرشادات لبدائل JavaScript الخالصة/WASM
* `ميزة` أضيفت مصفوفة قبول دون اتصال للحزم الفعلية dayjs 1.11.13 وlodash 4.17.21 وzod 4.1.5 وuuid 13.0.0 وnanoid 5.1.5 عبر ملفي Rhino وNode؛ وأصبحت سياسة resolver بالمراجعة 3 تنتقل من JavaScript وقت التشغيل إلى `@types` المثبتة من دون تجاوز التصريحات المضمّنة
* `ميزة` تمت مزامنة انواع packages بين compiler وAce: تدخل package `types`/`typings` وTypeScript 6 `typesVersions` وnested declaration imports و`@types` المثبتة الان في frozen type layer واحدة; تتطابق dayjs completion وhover وstrict TS2322 diagnostics في Rhino وNode profiles
* `ميزة` تم تفعيل `compilerAvailable` و`projectCompilation` و`semanticDiagnostics` و`sourceMapV3` معا (capability mask 15), مع تجميع TypeScript Program كامل وstructured diagnostics وملفات Source Map v3 خارجية متطابقة
* `ميزة` تمت اضافة تجميع مشاريع Rhino `.ts/.tsx` العام مع مسارات UTF-8 وAutoJs6 native TSX UI lowering; ويطبق controlled tsconfig revision 3 على Rhino وNodeNext مع 20 boolean options وخياري `target`/`lib` المقيدين بالprofile, مع بقاء طلبات Rhino revision 2 متوافقة
* `ميزة` تمت اضافة تجميع NodeNext revision 2 العام لملفات `.mts/.cts` و`.ts` ضمن المشروع مع انتاج `.mjs/.cjs/.js` حسب source kind وpackage type
* `ميزة` تم دمج compiler مع تنفيذ AutoJs6 وclickable compile diagnostics وruntime stack mapping والمشاريع متعددة الملفات وdynamic import mapping ومداخل Tasker/الجدولة ومسار APK Builder للمشاريع المشفرة في الذاكرة; وتحتوي الحزم على JS/maps المجمعة دون مصادر TS
* `ميزة` تمت مواءمة declarations لمحرر Ace وسلوك TypeScript 6.0.3 مع التجميع قبل التنفيذ
* `ميزة` يضيف controlled tsconfig revision 4 aliases محلية للمشروع عبر `baseUrl`/`paths` في Rhino وNodeNext; وتبقى resolution داخل frozen snapshot, وتعاد كتابة emitted specifiers كruntime-relative modules صريحة, مع توافق دقيق لهويات revision 2/3
* `ميزة` تم تفعيل top-level `await` لمشاريع Node ESM بمدخل `.mts` او `.ts` مع `type: module` في الجذر; وينتج اعداد controlled ES2022 ملفات `.mjs/.js` مع Source Maps متطابقة للتنفيذ المباشر بواسطة plugin من Node.js Runtime
* `ميزة` تمت اضافة package boundaries خاضعة للتحكم لworkspace في Node ضمن `packages/<name>` و`packages/@scope/<name>`; ويمكن لاقرب `package.json.type` مزج `.ts` بنمط ESM وCommonJS في مشروع واحد, مع بقاء `scripts` محظورة
* `ميزة` تنفذ إصدارات Node Runtime المتوافقة الآن مداخل ESM و dynamic `import()` عبر رابط V8 الأصلي مع الحفاظ على التبعيات الدورية وعمليات التصدير القابلة للتغيير و live binding عبر إعادة التصدير; ينتقل رسم `.mts` من أربع وحدات من `initial=1` إلى `updated=42`
* `ميزة` أضيفت طبقة اعتماديات `node_modules` للقراءة فقط وبحصة مستقلة مع حل bare/scoped packages, بما يشمل subpath `exports` وشروط `types`/`import`/`require` وfallback `types`/`typings`/`module`/`main`/`index` واختبار Program كامل لـ dayjs + zod; تصل exact layer نفسها الآن الى runtime حيث يختار Rhino مداخل CommonJS/JSON `require` مع اخطاء مستقرة لـ ESM-only وينفذ Node حزم ESM/CJS/dual عبر private workspace overlay لا يعيد كتابة الاعتماديات
* `تحسين` إضافة revision 1 اختيارية لجلسة المشروع: تشتق الخدمة هوية لكل caller/project للاحتفاظ بـ Worker realm محدود وإعادة استخدام SourceFile ذي إصدار digest وincremental builder والمخرجات غير المتغيرة بين التشغيلات; تبقى طلبات legacy باردة بالكامل وتُسقط كل الجلسات عند ضغط الذاكرة
* `تحسين` تمت اضافة deterministic cross-execution cache reuse; وتكتمل hits المقاسة خلال 18-63 ms كما خفض bounded input batching كلفة ingress بنسبة 40%-57% على الاجهزة المرصودة
* `تحسين` رفعت حدود الاخراج العادية الى 512 artifacts و16 MiB لكل JavaScript او map و64 MiB اجمالا، كما رفعت ordinary caller input الى revision 3 بسعة 4096 files و8 MiB لكل file و64 MiB اجمالا؛ وتبقى declarations المدمجة خارج caller quota بينما يحتفظ hosts revision 2 بمسار التوافق 512 files / 8 MiB
* `تحسين` تم خفض cold project ingress اكثر عبر batching لما يصل الى ستة middle frames مع بقاء الحد الاقصى اربعة payload chunks; وانخفض fixture الثابت المكون من 109 files من 97 الى 68 envelopes وتحسن وسيط compiler وingress عبر اربع مجموعات Android/WebView

# v0.5.0

###### 2026/07/27

* `تلميح` اكتملت الآن جميع بوابات الخروج من R1، بما في ذلك مصفوفة runtime للـ modern-provider Chrome 119 على API 24/25؛ وتبقى `compilerAvailable=false` الحالة المعتمدة لأن تجميع المشاريع في الإنتاج يندرج ضمن R2
* `إصلاح` يحرر service destruction كلا من WebView وWorker وMessagePort وServiceWorker client وpending requests وHandler callbacks قبل نشر close report وتنبيه waiters; كما ازيل السباق بين deadline وterminal publication
* `إصلاح` ربطت مراقبة `/proc` وFD ب`(pid,starttime)` وتفشل بشكل مغلق عند غياب output او وجود shell output جزئي, مع تجنب سباق UiAutomation finish اثناء process exit polling
* `تحسين` تم التحقق من 10 cold compiler processes و100 hot prewarms على كل جهاز Android 12 وAndroid 13; وتعود FD الخاصة بcompiler service بدقة الى baseline دون staging archives متبقية
* `تحسين` اجتازت حالات none وNode-only وAce-only وNode+Ace على API 33 مع WebView 109; وتمنع static gate كلا من production source وmanifest وdirect dependencies من اكتشاف Node/Ace او الاعتماد عليهما

# v0.4.0

###### 2026/07/27

* `تلميح` تظل `compilerAvailable=false` الحالة المعتمدة في v0.4.0: يجتاز API 24 بوابات Bundle/FD transport فقط لان WebView القديم لا يستطيع تحليل JavaScript الاصلي لcompiler TypeScript 6.0.3; ولا تزال API 24/25 modern-provider matrix غير مكتملة
* `إصلاح` رفض FD في raw Bundle transport قبل deserialization وتحرير transport copies في مسارات رفض prewarm وcompilation وcancellation
* `إصلاح` قصر string arrays في Bundle metadata على runtime type الفعلي `String[]` ورفض top-level null values وParcelable arrays وBinder وSerializable وnested Bundle
* `إصلاح` دمج تنفيذ timeout recovery حسب epoch لمنع stale recovery من تدمير replacement session; وتتحقق بوابة حتمية من تعافي queued probe بعد timeout متتاليين مدة كل منهما 1 ms
* `تحسين` اجتياز بوابات الخروج الحقيقي لWebView renderer على Android 12 وAndroid 13: يحصل الخروج الاول على retry واحد فقط, ويفشل الخروج الثاني بشكل حتمي, ويتعافى probe العادي التالي
* `تحسين` ثبات distribution/declarations fingerprints خلال 10 عمليات restart لprocess `:typescript_compiler` على كل جهاز Android 12 وAndroid 13; واجتاز API 24 بشكل منفصل ست بوابات Bundle/FD transport

# v0.3.0

###### 2026/07/27

* `تلميح` تظل `compilerAvailable=false` الحالة المعتمدة في v0.3.0: لا ينفذ prewarm في R1 سوى golden probe داخل compiler host المقيد, ويظل تجميع المشاريع غير متاح حتى اكتمال R2
* `ميزة` انشاء WebView/Worker compiler host في عملية `:typescript_compiler` المخصصة مع HTTPS asset origin خاص وresource allowlist دقيقة وWebMessagePort وقدرات network وfile وcontent وstorage وwindow مقيدة
* `ميزة` يقوم prewarm في R1 بتحميل runtime الحقيقي لTypeScript 6.0.3 والتحقق من runtime version وenum emit وstructured syntax diagnostic وSource Map v3 وoutput fingerprints الثابتة وعدم وجود inline source content
* `تحسين` تغطية 100 hot probes لكل جهاز Android 12 وAndroid 13 مع recovery عبر اعادة بناء Worker بعد timeout, والتحقق من minified release بواسطة helper مستقل على Android 13 مع بقاء جميع project compilation capabilities على false
* `تبعية` اضافة AndroidX WebKit الاصدار 1.14.0

# v0.2.0

###### 2026/07/27

* `تلميح` تظل `compilerAvailable=false` الحالة المعتمدة في v0.2.0: لا ينفذ R1 سوى اعداد compiler distribution والتحقق منه ومن IPC/FD transport, ويظل تجميع المشاريع غير متاح حتى اكتمال R2
* `ميزة` انشاء pipeline قابل لاعادة الانتاج لتوزيع TypeScript 6.0.3 الرسمي يتحقق من SHA-1 وSHA-256 وSRI SHA-512, ويستخرج بامان allowlist صارمة لادخالات tar, وينتج `distribution.json` canonical مع fingerprints للcompiler وstandard libraries وgenerator والتوزيع
* `ميزة` تعزيز بوابات محتوى APK لوضعي debug/release باعادة حساب bytes المضمنة ومقارنتها مع `distribution.json`, وفرض وجود نسخة واحدة فقط من `lib/typescript.js` ضمن allowlist, والتحقق من اكتمال declarations وlicense وthird-party notice
* `ميزة` تغطي اختبارات instrumentation اكتشاف خدمة Binder البعيدة الحقيقية `:typescript_compiler` وقدراتها ورفض R0 المتزامن, مع التحقق من بقاء FD التي يملكها المستدعي صالحة بعد الرفض, ومن أن descriptors غير الصالحة أو المشتركة لا تشغل أي callback خلال نافذة مراقبة قصيرة ومحددة
* `تبعية` اضافة AndroidX Test Runner الاصدار 1.7.0
* `تبعية` اضافة AndroidX Test JUnit Extension الاصدار 1.3.0

# v0.1.0

###### 2026/07/27

* `تلميح` تشير `compilerAvailable=false` إلى أن R0 يوفر اكتشاف الملحق وعقد تجميع مؤقت فقط, ولا يمكنه تجميع TypeScript أو تشغيله بعد
* `ميزة` إنشاء مشروع مستقل لملحق واجهة تجميع TypeScript في AutoJs6, مع تثبيت TypeScript 6.0.3 وعدم الاعتماد على ملحق Node.js Runtime
* `ميزة` توفير اكتشاف الملحق والتفاوض على قدرات المترجم عبر خدمتي `org.autojs.plugin.INFO` و`org.autojs.plugin.typescript.COMPILER` المحميتين بإذن `org.autojs.permission.PLUGIN`
* `ميزة` تشغيل خدمة المترجم في عملية `:typescript_compiler` المخصصة, مع Binder envelope مؤقت ينقل بيانات `Bundle` وصفية صغيرة وملفات archive للإدخال/الإخراج عبر `ParcelFileDescriptor`
* `ميزة` إضافة بوابات R0 آلية لعقد API والقبول/الرفض وقفل توزيع المترجم والاستقلال عن Node Runtime وLint ومحتويات universal APK
