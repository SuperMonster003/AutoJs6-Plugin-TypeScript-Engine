تتيح TypeScript Engine لـ AutoJs6 تشغيل TypeScript: عند تشغيل ملف `.ts` أو `.tsx` أو `.mts` أو `.cts` تفحص هذه الإضافة الشيفرة وتترجمها باستخدام TypeScript 6.0.3 المدمجة, ثم يُنفَّذ JavaScript الناتج على محرك Rhino في AutoJs6 أو بإضافة Node.js Runtime. ولا حاجة إلى تشغيل `tsc` بنفسك.

### البدء

1. فعّل هذه الإضافة في مركز الإضافات في AutoJs6.
2. أنشئ في AutoJs6 ملفا ينتهي بـ `.ts` واكتب فيه شيفرة TypeScript; انظر المثال أدناه.
3. شغّل الملف كالمعتاد. بعد نجاح الترجمة يعمل السكربت على محرك Rhino; وعند فشلها تظهر تشخيصات مع مواضع الملفات, ولا يُنفَّذ أي ناتج قديم.

### الميزات الرئيسية

- **فحص الأنواع**: يُبلَّغ عن أخطاء الأنواع والصياغة عند الترجمة, ولا يعمل السكربت ما دامت الأخطاء قائمة.
- **Rhino و Node.js**: تعمل السكربتات والمشاريع العادية على محرك Rhino في AutoJs6; أما المشاريع التي تعلن `"type": "node"` فتعمل بإضافة Node.js Runtime, مع دعم وحدات ES و `await` في المستوى الأعلى.
- **واجهات TSX**: يمكن لمشاريع Rhino كتابة واجهات AutoJs6 في ملفات `.tsx` (مع `"ui";` في السطر الأول).
- **مواضع في الشيفرة المصدرية**: تشير تشخيصات الترجمة ومكدسات الاستدعاء أثناء التشغيل إلى شيفرة TypeScript المصدرية, لا إلى JavaScript الناتجة.
- **إعدادات المشروع**: يمكن للملف `tsconfig.json` في جذر المشروع ضبط خيارات المترجم مثل `strict` و `target` و `paths`.

### الاستخدام في السكربتات

سكربت بسيط, مثل `hello.ts`:

```ts
const message: string = "Hello from TypeScript";

console.log(message);
toast(message);
```

يحدد المشروع متعدد الملفات مدخله إلى ملف `.ts` في `project.json`; وعند إضافة `"type": "node"` تشغّله إضافة Node.js Runtime بدلا من ذلك:

```json
{
  "name": "hello-rhino",
  "main": "main.ts"
}
```

- تُترجم سكربتات Rhino بهدف ES2018, ويُخرَج `class` والدوال async كما هي, لذا يحتاج تشغيلها إلى AutoJs6 6.8.0 أو أحدث.
- لا تضبط `module` و `moduleResolution` و `outDir` و `sourceMap` و `noEmit` و `types` في `tsconfig.json`; فهذه الإضافة تديرها.
- لا تدعم مشاريع Node.js الملفات `.tsx`; ولا تُدعم حزم npm التي تحتاج إلى بناء أصلي (addon) أو التي تحتوي على سكربتات تثبيت.
- تستمر كل ترجمة 30 ثانية كحد أقصى افتراضيا.

### المتطلبات

- Android 7.0 أو أحدث و AutoJs6 6.8.0 أو أحدث.
- Chrome أو Android System WebView 119 أو أحدث, لأن المترجم يعمل داخل WebView.
- تحتاج مشاريع Node.js إلى إضافة Node.js Runtime; ولا تحتاج إليها سكربتات Rhino.
- يجب أن تكون AutoJs6 وهذه الإضافة موقعتين بالتوقيع نفسه.

### الأسئلة الشائعة

**يظهر `ERR_AUTOJS6_TYPESCRIPT_COMPILER_UNAVAILABLE` عند التشغيل**

تعذر بدء المترجم. السبب الأكثر شيوعا هو أن WebView أقدم من 119, وعندها تذكر وحدة التحكم الإصدار المطلوب والإصدار الحالي. حدّث Android System WebView أو Chrome من متجر التطبيقات ثم أعد المحاولة.

**يظهر `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_DIAGNOSTICS` عند التشغيل**

في الشيفرة أخطاء أنواع أو صياغة, لذا لم يُنفَّذ شيء. أصلحها بالاعتماد على اسم الملف والسطر والعمود ورقم TS في التشخيصات ثم شغّل مجددا.

**يظهر `ERR_AUTOJS6_TYPESCRIPT_COMPILER_REQUIRED` عند التشغيل**

لم تحصل AutoJs6 على نتيجة ترجمة: هذه الإضافة غير مثبتة أو غير مفعّلة أو لا تطابق إصدار AutoJs6. فعّل هذه الإضافة في مركز الإضافات وتأكد من أنهما من مصدر الإصدار نفسه.

**يظهر `ERR_AUTOJS6_TYPESCRIPT_COMPILATION_TIMEOUT` عند التشغيل**

تجاوزت الترجمة حدها الزمني (30 ثانية افتراضيا). ابحث عن أنواع شديدة التعقيد أو قلل الملفات التي يترجمها المشروع.

أنواع المشاريع والإعدادات ورموز الأخطاء في [البدء السريع (بالصينية المبسطة)](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/QUICK_START.md) و [قائمة رموز الأخطاء (بالصينية المبسطة)](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine/blob/master/docs/user/ERRORS.md), ومعلومات أخرى في [صفحة المشروع](https://github.com/SuperMonster003/AutoJs6-Plugin-TypeScript-Engine).
