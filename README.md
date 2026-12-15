# کد رنگ مقاومت | Resistor Color Code

اپلیکیشن اندرویدی برای محاسبه، تبدیل و یادگیری کد رنگ مقاومت‌های الکترونیکی. برنامه با رابط فارسی و راست‌چین طراحی شده و برای استفاده در کلاس، کارگاه و میز تعمیرات مناسب است.

**نام برنامه:** کد رنگ مقاومت  
**English name:** Resistor Color Code  
**نسخه فعلی در تنظیمات پروژه:** 1.2 (versionCode: 3)  
**شناسه بسته:** `com.resistorcode.mvqrxz`

---

## امکانات

- محاسبه مقدار مقاومت با انتخاب رنگ نوارها روی نمایش سه‌بعدی مقاومت
- پشتیبانی از مقاومت‌های ۴، ۵ و ۶ نواره
- نمایش مقدار مقاومت، تلورانس، ضریب دمایی و بازه مجاز
- تبدیل مقدار مقاومت به کد رنگ با ورود مقدار بر حسب اهم، کیلواهم یا مگااهم
- پیشنهاد نزدیک‌ترین مقدار قابل نمایش در کد رنگ، در صورت نیاز
- جدول مرجع ۱۲ رنگ شامل رقم، ضریب، تلورانس و ضریب دمایی
- فیلتر جدول رنگ‌ها بر اساس نوع اطلاعات
- رابط کاربری فارسی و راست‌چین
- پوسته روشن و تاریک
- عملکرد آفلاین؛ برنامه برای قابلیت‌های اصلی به اتصال اینترنت نیاز ندارد

## استاندارد مرجع

مقادیر و نگاشت رنگ‌ها بر پایه استاندارد **IEC 60062** ارائه شده‌اند. اشاره به این استاندارد به معنی تأییدیه یا گواهی رسمی از سوی IEC نیست.

## تصاویر برنامه

تصاویر محیط برنامه را می‌توان در این بخش اضافه کرد. برای نمونه:

<!--
![صفحه اصلی](docs/screenshots/home.png)
![ماشین‌حساب کد رنگ](docs/screenshots/calculator.png)
![جدول رنگ‌ها](docs/screenshots/color-chart.png)
-->

## فناوری‌ها

- Android
- Kotlin
- Jetpack Compose
- Material 3
- AndroidX DataStore
- Kotlin Coroutines
- Gradle و Version Catalog

## پیش‌نیازهای توسعه

برای باز کردن و ساخت پروژه به ابزارهای زیر نیاز دارید:

- Android Studio سازگار با نسخه Android Gradle Plugin پروژه
- JDK 17
- Android SDK و Build Tools موردنیاز پروژه
- دسترسی به مخازن وابستگی‌ها برای دریافت اولیه کتابخانه‌ها

حداقل نسخه اندروید در تنظیمات فعلی پروژه **Android 7.0 (API 24)** است. مقدار target SDK فعلی **API 36** است.

## ساخت پروژه

مخزن را دریافت کنید:

```bash
git clone https://github.com/veisimohammad/resistor-color-code.git
cd resistor-color-code
```

سپس پروژه را در Android Studio باز و Gradle Sync را اجرا کنید.

برای ساخت نسخه Debug از ترمینال ریشه پروژه:

**Linux / macOS**
```bash
./gradlew assembleDebug
```

**Windows**
```bat
gradlew.bat assembleDebug
```

خروجی معمول نسخه Debug:

```
app/build/outputs/apk/debug/app-debug.apk
```

## ساخت نسخه Release امضاشده

ساخت نسخه انتشار به فایل keystore و اطلاعات امضا نیاز دارد. اطلاعات محرمانه امضا را در مخزن عمومی قرار ندهید.

گردش‌کار GitHub Actions این مخزن از سه Repository Secret زیر استفاده می‌کند:

- `KEYSTORE_BASE64`: محتوای فایل keystore به‌صورت Base64
- `STORE_PASSWORD`: رمز keystore
- `KEY_PASSWORD`: رمز کلید

در صورت تنظیم صحیح این Secrets، با push روی شاخه‌های پیکربندی‌شده یا اجرای دستی workflow، فرایند تست، ساخت APK انتشار، بررسی امضا و بارگذاری Artifact اجرا می‌شود.

فایل خروجی در Actions با نام Artifact زیر منتشر می‌شود:

`resistor-color-code-release`

> برای به‌روزرسانی نصب‌های قبلی، شناسه بسته و کلید امضای برنامه باید با نسخه نصب‌شده سازگار بمانند. تغییر شناسه بسته، برنامه را از دید اندروید یک اپلیکیشن جداگانه می‌کند.

## ساختار کلی پروژه

```
.
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/          # کدهای Kotlin
│   │       ├── res/           # منابع، آیکن‌ها و رشته‌ها
│   │       └── AndroidManifest.xml
│   └── build.gradle.kts
├── gradle/
│   └── libs.versions.toml     # نسخه‌ها و وابستگی‌ها
├── .github/
│   └── workflows/             # گردش‌کارهای ساخت خودکار
├── build.gradle.kts
├── settings.gradle.kts
└── gradlew
```

## توسعه‌دهنده

**مهندس محمد ویسی**  
طراحی و توسعه اپلیکیشن کد رنگ مقاومت

## زبان

- فارسی (رابط اصلی)
- English (مستندات این مخزن)

## مجوز استفاده

در حال حاضر مجوز متن‌باز مشخصی برای این مخزن اعلام نشده است. تا زمان افزودن فایل مجوز، حقوق استفاده و بازتوزیع کد و منابع محفوظ است و نباید فرض شود که استفاده، تغییر یا بازنشر آن تحت یک مجوز متن‌باز آزاد است.

---

# English

Resistor Color Code is an Android application for calculating, converting, and learning electronic resistor color codes. It provides a Persian right-to-left interface and is designed for students, electronics learners, technicians, and hobbyists.

## Features

- Interactive resistor color-band calculator with a 3D resistor view
- Supports 4-band, 5-band, and 6-band resistors
- Displays resistance, tolerance, temperature coefficient, and allowable range
- Converts resistance values in ohms, kilo-ohms, and mega-ohms into color bands
- Suggests the nearest representable value when an exact color code is unavailable
- Reference chart for 12 standard colors, with digit, multiplier, tolerance, and temperature-coefficient data
- Filters for the reference chart
- Persian RTL interface
- Light and dark themes
- Core functionality works offline

## Reference standard

Color mappings and values are based on **IEC 60062**. This reference does not imply official IEC certification or endorsement.

## Technology

- Kotlin
- Jetpack Compose and Material 3
- AndroidX DataStore
- Kotlin Coroutines
- Gradle Version Catalog

## Requirements

- Android Studio compatible with the project's Android Gradle Plugin
- JDK 17
- Required Android SDK and Build Tools

Minimum Android version: **Android 7.0 (API 24)**. Current target SDK: **API 36**.

## Build

```bash
git clone https://github.com/veisimohammad/resistor-color-code.git
cd resistor-color-code
./gradlew assembleDebug
```

On Windows, use:

```bat
gradlew.bat assembleDebug
```

The debug APK is generated at:

```
app/build/outputs/apk/debug/app-debug.apk
```

## Release build

A signed release build requires a keystore. The repository's GitHub Actions workflow reads these repository secrets:

- `KEYSTORE_BASE64`
- `STORE_PASSWORD`
- `KEY_PASSWORD`

Never commit signing credentials or keystore files to the repository. The workflow runs tests, builds the release APK, verifies its signature, and uploads an artifact named `resistor-color-code-release`.

## Developer

**Mohammad Veisi**  
Designer and developer of Resistor Color Code.

## License

No open-source license has currently been specified for this repository. Do not assume that redistribution or modification is permitted under an open-source license until a license file is added.
