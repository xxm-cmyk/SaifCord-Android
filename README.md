# SaifCord Android

**SC_- · Founded by Saif**

عميل SaifCord لنظام Android، يُطوَّر كتطبيق مستقل باستخدام Kotlin وJetpack Compose.

[![License: GPL-3.0-or-later](https://img.shields.io/badge/License-GPL--3.0--or--later-blue.svg)](LICENSE)

## العربية

### عن المشروع

SaifCord Android هو تطبيق Android مستقل ضمن منظومة SaifCord. لا ينسخ بنية عميل Windows؛ بل يستخدم بنية Android أصلية، مع التخطيط للاتصال بمصادر SaifCord المشتركة للحصول على معلومات الإصدارات والإضافات المتوافقة مع Android.

### الحالة الحالية

المشروع في مرحلة التأسيس. الإصدار الحالي يوفّر هيكل تطبيق Android أصلي وواجهة مدير عربية RTL مستوحاة من ألوان وتنظيم Discord، مع صفحات للرئيسية والإضافات والإعدادات. أزرار التحديث والتثبيت توضح حالة التطوير فقط؛ لا ينفّذ التطبيق حاليًا تنزيل APK أو تثبيت Discord أو استبداله، ولا يحمّل الإضافات بعد.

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
- [ ] دعم كتالوج إضافات Android المتوافقة فقط.

### علاقة المشروع بـ SaifCord

- مشروع Windows: https://github.com/xxm-cmyk/SaifCord
- مشروع Android: https://github.com/xxm-cmyk/SaifCord-Android

سيبقى كود Android مستقلًا، بينما يمكن مشاركة بيانات الإصدارات وبيانات الإضافات بين المشروعين. إضافات Windows ليست متوافقة تلقائيًا مع Android.

### الترخيص

هذا المشروع مرخّص بموجب GNU General Public License الإصدار 3 أو أي إصدار أحدث، وفقًا لملف [LICENSE](LICENSE). راجع إشعارات كل اعتماد خارجي قبل إعادة توزيعه.

### إخلاء المسؤولية

SaifCord Android مشروع غير رسمي وغير تابع إلى Discord Inc. لا يوفّر هذا المشروع حاليًا عميل Discord جاهزًا أو طريقة لتجاوز أنظمة Discord. أسماء Discord وAndroid والعلامات الأخرى مملوكة لأصحابها.

---

## English

SaifCord Android is an independent native Android application within the SaifCord project family. It is built with Kotlin and Jetpack Compose rather than copying the Windows client's architecture.

The repository currently contains the native Android project structure and an Arabic RTL manager UI inspired by Discord's dark interface and blue accent. It includes Home, Plugins, and Settings screens. APK downloads, installation, Discord replacement, live update checks, and plugin delivery are **not implemented yet**.

### Planned integration

The Android app may consume shared release metadata and an Android-compatible plugin catalog from the main SaifCord repository. Windows plugins are not assumed to work on Android.

### Build

Open the repository root in Android Studio, allow Gradle sync to finish, then run the `app` configuration on an Android device or emulator.

Requirements: JDK 17, Android SDK 36, and an Android Studio version compatible with Android Gradle Plugin 8.13.x.

### License

Licensed under the GNU General Public License, version 3 or (at your option) any later version. See [LICENSE](LICENSE).

SaifCord Android is not affiliated with or endorsed by Discord Inc.
