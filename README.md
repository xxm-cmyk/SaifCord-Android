# SaifCord Android

**SC_- · Founded by Saif**

تطبيق SaifCord مستقل لنظام Android، مبني باستخدام Kotlin وJetpack Compose.

[![License: GPL-3.0-or-later](https://img.shields.io/badge/License-GPL--3.0--or--later-blue.svg)](LICENSE)

## العربية

### عن المشروع

SaifCord Android هو مشروع عميل مستقل بواجهة عربية RTL وتجربة استخدام مخصصة للجوال. لا ينسخ بنية عميل Windows، ويملك نظام إضافات Android منفصلًا.

### الحالة الحالية

الإصدار **0.2.0 Preview** ينقل المشروع من واجهة مدير أولية إلى نموذج واجهة عميل مستقل. يحتوي حاليًا على:
- شاشة دردشة تجريبية مع اختيار السيرفر والقناة.
- إرسال رسائل محلية تظهر داخل المحادثة الحالية.
- قائمة رسائل خاصة تجريبية.
- صفحة أصدقاء مع نموذج طلب تجريبي.
- صفحة إضافات مرتبطة بمفهوم Android Plugin API.
- إعدادات أولية وتفضيلات محلية.
- واجهة عربية RTL وتصميم داكن مناسب للجوال.

**مهم:** لا يوجد اتصال حي بخوادم Discord في هذا الإصدار. السيرفرات والأصدقاء والرسائل بيانات تجريبية محفوظة في الذاكرة، وتختفي عند إغلاق التطبيق. لا يوجد تسجيل دخول Discord أو مزامنة أو إرسال رسائل حقيقية حتى الآن.

### حدود التكامل

Discord لا يوفّر واجهة رسمية عامة تسمح لتطبيق طرف ثالث بالتصرف كعميل مستخدم كامل بديل للتطبيق الرسمي. لذلك سيعتمد أي تكامل مستقبلي على واجهات Discord الرسمية والصلاحيات المسموح بها، ولن يستخدم أتمتة حسابات المستخدمين أو استخراج رموز الدخول.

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

المتطلبات:
- JDK 17
- Android SDK 36
- Android Gradle Plugin 8.13.x

### خطة العمل

- [x] تأسيس مشروع Android أصلي.
- [x] إعداد واجهة عربية من اليمين إلى اليسار.
- [x] إنشاء نموذج واجهة عميل مستقل للجوال.
- [x] بناء شاشات الدردشة والرسائل والأصدقاء والإضافات والإعدادات.
- [x] إضافة إرسال رسائل محلية للمعاينة.
- [x] تأسيس Plugin API مستقل داخل وحدة Gradle باسم `plugin-api`.
- [x] إضافة سجل إضافات Android ومدير دورة الحياة وحفظ حالة التفعيل.
- [ ] اختبار البناء على Android Studio ومحاكي فعلي.
- [ ] إضافة تخزين محلي دائم للمحادثات والإعدادات.
- [ ] دراسة تكاملات Discord الرسمية المتاحة.
- [ ] تصميم حزم إضافات خارجية مع التوقيع والتحقق والصلاحيات.

### نظام إضافات Android

يوفر المشروع وحدة `plugin-api` مستقلة، وسجلًا للإضافات، ودورة حياة للتفعيل والإيقاف، وحفظًا لحالة الإضافات. راجع [دليل نظام الإضافات](docs/ANDROID_PLUGIN_SYSTEM.md).

الإصدار الحالي لا يثبّت حزم إضافات خارجية ولا يشغّل ملفات APK أو DEX أو JavaScript مجهولة. إضافات Windows وAndroid غير متوافقة تلقائيًا.

### علاقة المشروع بـ SaifCord

- مشروع Windows: https://github.com/xxm-cmyk/SaifCord
- مشروع Android: https://github.com/xxm-cmyk/SaifCord-Android

### الترخيص

هذا المشروع مرخّص بموجب GNU General Public License الإصدار 3 أو أي إصدار أحدث. راجع [LICENSE](LICENSE) وإشعارات الاعتمادات الخارجية.

### إخلاء المسؤولية

SaifCord Android مشروع غير رسمي وغير تابع إلى Discord Inc. أسماء Discord وAndroid والعلامات الأخرى مملوكة لأصحابها.

---

## English

SaifCord Android is an independent, Arabic RTL Android client prototype built with Kotlin and Jetpack Compose.

Version **0.2.0 Preview** introduces a mobile client-style interface with demo servers, channels, local chat messages, direct-message previews, friends, plugin information, and settings.

This is currently a **local UI prototype**, not a connected Discord client. Demo content is in-memory and disappears when the app process ends. Discord sign-in, live synchronization, and real message delivery are not implemented. Future integrations will use supported official Discord APIs and permissions.

The project includes a separate Android plugin API/runtime. External plugin package installation and dynamic execution are not implemented.

### Build

Open the repository root in Android Studio, allow Gradle sync to finish, then run the `app` configuration on an Android device or emulator.

Requirements: JDK 17, Android SDK 36, and Android Gradle Plugin 8.13.x.

### License

Licensed under the GNU General Public License, version 3 or (at your option) any later version. See [LICENSE](LICENSE).

SaifCord Android is not affiliated with or endorsed by Discord Inc.
