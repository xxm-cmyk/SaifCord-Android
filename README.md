# SaifCord Android

**SC_- · Founded by Saif**

عميل SaifCord لنظام Android، يُطوَّر كتطبيق مستقل باستخدام Kotlin وJetpack Compose.

[![License: GPL-3.0-or-later](https://img.shields.io/badge/License-GPL--3.0--or--later-blue.svg)](LICENSE)

## العربية

### عن المشروع

SaifCord Android هو تطبيق Android مستقل ضمن منظومة SaifCord. لا ينسخ بنية عميل Windows؛ بل يستخدم بنية Android أصلية، مع التخطيط للاتصال بمصادر SaifCord المشتركة للحصول على معلومات الإصدارات والإضافات المتوافقة مع Android.

### الحالة الحالية

المشروع في مرحلة التأسيس. الإصدار الحالي يوفّر هيكل تطبيق Android أصلي وواجهة مدير عربية RTL مستوحاة من ألوان وتنظيم Discord، مع صفحات للرئيسية والإضافات والإعدادات. أزرار التحديث والتثبيت توضح حالة التطوير فقط؛ لا ينفّذ التطبيق حاليًا تنزيل APK أو تثبيت Discord أو استبداله. محرك الإضافات الأساسي موجود، لكن لا توجد إضافات Android مسجلة أو حزم خارجية قابلة للتنزيل بعد.

### التقنية

- Kotlin
- Jetpack Compose
- Material 3
- Gradle
- Android Studio

### فتح المشروع

1. نزّل المستودع أو استنسخه.
2. افتح مجلد المشروع في Android Studio.
3. انتظر مزامنة Gradle.
4. شغّل تطبيق `app` على محاكي أو جهاز Android.

المتطلبات المقترحة:
- Android Studio بإصدار يدعم Android Gradle Plugin 8.13.x.
- JDK 17.
- Android SDK 36.

### خطة العمل

- [x] تأسيس مشروع Android أصلي.
- [x] إعداد واجهة عربية من اليمين إلى اليسار.
- [x] بناء واجهة مدير عربية مستوحاة من تجربة Discord وألوانه.
- [x] إضافة تنقل بين الرئيسية والإضافات والإعدادات.
- [x] إضافة بطاقات حالة التطبيق ومركز تحديثات أولي.
- [ ] ربط بيانات الإصدارات بمستودع SaifCord الأساسي.
- [ ] إنشاء نظام تنزيل وتحقق من ملفات Android.
- [ ] بناء آلية تثبيت واضحة وآمنة للنسخة المستقلة أو الاستبدال.
- [x] تأسيس Plugin API مستقل داخل وحدة Gradle باسم `plugin-api`.
- [x] إضافة سجل إضافات Android ومدير دورة الحياة وحفظ حالة التفعيل.
- [x] إضافة صفحة عربية لإدارة الإضافات وحالة توافق API.
- [ ] دعم تثبيت حزم إضافات Android الخارجية بعد تصميم التوقيع والتحقق والصلاحيات.

### نظام إضافات Android

يوفر المشروع وحدة `plugin-api` مستقلة، وسجلًا للإضافات، ودورة حياة للتفعيل والإيقاف، وحفظًا لحالة الإضافات. راجع [دليل نظام الإضافات](docs/ANDROID_PLUGIN_SYSTEM.md) لمعرفة طريقة بناء إضافة Android.

الإصدار الحالي لا يشغّل ملفات APK أو DEX أو JavaScript مجهولة، ولا يثبت إضافات خارجية بعد. إضافات Windows وAndroid تستخدمان واجهتين مختلفتين.

### علاقة المشروع بـ SaifCord

- مشروع Windows: https://github.com/xxm-cmyk/SaifCord
- مشروع Android: https://github.com/xxm-cmyk/SaifCord-Android

سيبقى كود Android مستقلًا، بينما يمكن مشاركة بيانات الإصدارات وبيانات الإضافات بين المشروعين. إضافات Windows ليست متوافقة تلقائيًا مع Android. لدى Android وحدة API مستقلة باسم `plugin-api`، وتعمل النسخة الحالية بإضافات Android المضمّنة والمسجلة صراحةً داخل التطبيق. تثبيت إضافات خارجية وتنزيلها غير متاح بعد.

### الترخيص

هذا المشروع مرخّص بموجب GNU General Public License الإصدار 3 أو أي إصدار أحدث، وفقًا لملف [LICENSE](LICENSE). راجع إشعارات كل اعتماد خارجي قبل إعادة توزيعه.

### إخلاء المسؤولية

SaifCord Android مشروع غير رسمي وغير تابع إلى Discord Inc. لا يوفّر هذا المشروع حاليًا عميل Discord جاهزًا أو طريقة لتجاوز أنظمة Discord. أسماء Discord وAndroid والعلامات الأخرى مملوكة لأصحابها.

---

## English

SaifCord Android is an independent native Android application within the SaifCord project family. It is built with Kotlin and Jetpack Compose rather than copying the Windows client's architecture.

The repository currently contains the native Android project structure, an Arabic RTL manager UI inspired by Discord's dark interface, and the first version of a standalone Android plugin API/runtime. There are no registered plugin modules or downloadable plugin packages yet. APK downloads, installation, Discord replacement, and live update checks are **not implemented yet**.

### Planned integration

The Android app has a standalone `plugin-api` Gradle module, an explicit plugin registry, lifecycle management, and persisted enabled state. Android plugins are separate from Windows plugins. The current runtime registers reviewed plugin modules bundled with the host; external plugin package installation is not implemented yet. See [the Android plugin system guide](docs/ANDROID_PLUGIN_SYSTEM.md).

### Build

Open the repository root in Android Studio, allow Gradle sync to finish, then run the `app` configuration on an Android device or emulator.

Requirements: JDK 17, Android SDK 36, and an Android Studio version compatible with Android Gradle Plugin 8.13.x.

### License

Licensed under the GNU General Public License, version 3 or (at your option) any later version. See [LICENSE](LICENSE).

SaifCord Android is not affiliated with or endorsed by Discord Inc.
