# الموقع التعريفي الرسمي لتطبيق «كَنْزُ الدُّعَاءِ»

موقع ويب عربي متوافق مع الجوال مبني باستخدام **Vite + React + Tailwind CSS** داخل مجلد `docs/`، وجاهز للنشر التلقائي على **GitHub Pages**.

## التشغيل المحلي (npm)

```bash
cd docs
npm install
npm run dev
```

ولإنتاج نسخة البناء النهائية:

```bash
npm run build
npm run preview
```

## إضافة ملف التطبيق APK أو رابط Google Play

- **ملف APK مباشر:** ضع ملف التطبيق في المسار:
  `docs/public/downloads/kanz-al-dua.apk`
- **رابط خارجي أو Google Play:** افتح الملف:
  `docs/src/config/siteConfig.ts`
  وعدّل `apkDownloadUrl` أو غيّر `googlePlayEnabled` إلى `true` وأضف `googlePlayUrl`.

## التفعيل على GitHub Pages

1. ارفع التغييرات إلى GitHub.
2. افتح **Settings → Pages** في المستودع.
3. اختر **Source: GitHub Actions** ليعمل مسار `.github/workflows/deploy-website.yml` تلقائياً وينشر الموقع.
