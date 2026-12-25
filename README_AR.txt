=== مشروع Realme Update Hub (جاهز للبناء) ===

الطريقة 1: بناء APK عبر GitHub Actions (بدون تثبيت Android Studio)
1. أنشئ مستودعًا جديدًا (Repository) على GitHub.
2. ارفع جميع الملفات والمجلدات الموجودة داخل مجلد RealmeHub (بما فيها مجلد .github المخفي) إلى جذر المستودع.
3. ادخل إلى تبويب Actions في المستودع.
4. شغّل Workflow باسم "Build RealmeHub APK" (أو سيعمل تلقائيًا بعد الرفع إلى main/master).
5. بعد انتهاء البناء، نزّل الملف من قسم Artifacts باسم RealmeHub-debug-apk (يحتوي على app-debug.apk).

الطريقة 2: بناء APK على الكمبيوتر عبر Android Studio
1. افتح مجلد RealmeHub داخل Android Studio (JDK 17 و Android SDK 35 و Gradle 8.9).
2. انتظر اكتمال مزامنة Gradle.
3. اختر Build > Build Bundle(s) / APK(s) > Build APK(s).
4. ستجد الملف الناتج في:
   app/build/outputs/apk/debug/app-debug.apk
