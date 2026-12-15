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
## توسعه‌دهنده

**مهندس محمد ویسی**  
طراحی و توسعه اپلیکیشن کد رنگ مقاومت

## زبان

- فارسی (رابط اصلی)
- English (مستندات این مخزن)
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
## Developer

**Mohammad Veisi**  
Designer and developer of Resistor Color Code.

