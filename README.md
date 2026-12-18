# Content Control Center (مرکز کنترل محتوا)

[![Android CI](https://img.shields.io/badge/Platform-Android%2010%2B%20%28API%2029%2B%20%7C%20Target%2035%2F36%29-brightgreen.svg)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin%202.1.0-blue.svg)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/UI-Jetpack%20Compose%20M3-4285F4.svg)](https://developer.android.com/jetpack/compose)
[![Architecture](https://img.shields.io/badge/Architecture-Clean%20%2B%20Offline--First%20Multi--Module%20%2821%20Modules%29-orange.svg)](https://developer.android.com/topic/architecture)

**Content Control Center** is a professional, offline-first Android application designed for content creators, media producers, and project managers. Built with modern Android practices (**Jetpack Compose**, **Kotlin Coroutines/Flow**, **Room 2.8.5**, **DataStore**, and **Material 3**), it features a high-performance **Liquid Glass** aesthetic, native bilingual support (Persian / English), dual calendar integration (Solar Hijri / Gregorian), and a strict 21-module Clean Architecture.

---

## 🚀 Key Features

### 🎬 8-Stage Content Workflow Engine
Tracks content production through 8 milestone stages with automated progress calculation:
1. **Scenario Ready** (`12.5%`) – Initial concept and scenario draft.
2. **Script Approved** (`25.0%`) – Script finalized and approved.
3. **Shot List Ready** (`37.5%`) – Camera angles, storyboards, and scenes planned.
4. **Filming** (`50.0%`) – Video and audio recording phase.
5. **Editing** (`62.5%`) – Post-production assembly and cut.
6. **Review** (`75.0%`) – Director and client feedback loop.
7. **Approved** (`87.5%`) – Final render approved for distribution.
8. **Published** (`100.0%`) – Content live across social platforms.

### 📝 Rich Content & Scenario Management
- **Full Content Metadata:** Platform, goal, target audience, content pillar, speaker, cover text, shot list, equipment list, rental prices, editor notes, hashtags, asset links, and revision history.
- **Dedicated Scripting Engine:** Structured hooks, main script paragraphs, calls to action (CTAs), and post captions.

### 🌐 Native i18n & Dual Calendar Systems
- **Bilingual (Persian / English):** Dynamic RTL/LTR layout direction adjustment via `CompositionLocalProvider(LocalLayoutDirection)`.
- **Solar Hijri (Jalali / خورشیدی) & Gregorian Calendars:** Pure algorithmic Persian date conversion with Jalali month names (`فروردین` .. `اسفند`).
- **Multi-Currency Formatting:** Support for **Toman (تومان)**, **Rial (ریال)**, and **US Dollar ($)**.

### 🎨 Liquid Glass Design System
- Translucent glassmorphic surfaces (`LiquidGlassCard`, `LiquidGlassButton`, `LiquidGlassTextField`, `LiquidGlassChip`).
- Persisted Light/Dark theme switching powered by DataStore Preferences.

### 🔐 Offline-First Data Architecture & Security
- **17 Room Database Entities:** UUID v4 primary keys (`UUID.randomUUID().toString()`) generated client-side for offline entity linking.
- **Soft Delete Policy:** All tables feature `deletedAt: Long?` timestamp filtering. Active queries strictly use `WHERE deletedAt IS NULL`.
- **App-Private Storage & Local Backups:** Isolated file management (`context.filesDir`) with SHA-256 checksum indexing and ZIP archive import/export format.

---

## 🏗 Modular Architecture (21 Modules)

Feature modules depend strictly on `core*` infrastructure modules. No feature module depends on another feature module.

```
                                  +------------------------+
                                  |          :app          |
                                  +-----------+------------+
                                              |
                      +-----------------------+-----------------------+
                      |                                               |
       +--------------v-------+                     +-----------------v-----+
       |  :feature-projects   |                     |   :feature-calendar   |
       |  (and 13 features)   |                     |   ... (15 features)   |
       +--------------+-------+                     +-----------------+-----+
                      |                                               |
                      +-----------------------+-----------------------+
                                              |
+---------------------------------------------v---------------------------------------------+
|                                          :core*                                           |
|       (:core, :core-ui, :core-domain, :core-data, :core-database)                        |
+-------------------------------------------------------------------------------------------+
```

### Module Breakdown
- **`:app`** – Application entry point, navigation host, splash screen, onboarding, and modal navigation drawer.
- **`:core`** – Coroutine dispatchers, result wrappers, and common utilities.
- **`:core-ui`** – Liquid Glass Design System, Compose theme, brand colors (`#4F46E5` / `#F59E0B`), typography, and reusable components.
- **`:core-domain`** – Enterprise models (`Content`, `Scenario`, `Project`, etc.), workflow engine, date/currency formatters, security & backup contracts.
- **`:core-data`** – Repositories, DataStore preferences (`PreferencesRepositoryImpl`), local file manager (`FileManagerImpl`), and backup engine.
- **`:core-database`** – Room engine (`AppDatabase`), 17 Room entities, DAOs, and migration schemas.
- **`:feature-*` (15 Feature Modules)** – Modular presentation, domain, and data layers for Projects, Tasks, Calendar, Finance, Notes, Contacts, Goals, Files, Backup, Notifications, Settings, Security, Custom DB, Documents, and Reports.

---

## 🛠 Tech Stack

- **Language:** [Kotlin 2.1.0](https://kotlinlang.org/)
- **UI Framework:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Compose BOM 2024.12.01)
- **Design System:** Material 3 + Liquid Glass Style
- **Database:** [Room 2.8.5](https://developer.android.com/training/data-storage/room) with KSP (`com.google.devtools.ksp`)
- **Preferences:** [AndroidX DataStore Preferences 1.1.1](https://developer.android.com/topic/libraries/architecture/datastore)
- **Asynchronous Flow:** Kotlin Coroutines & Flow
- **Image Loading:** Coil Compose
- **Minimum SDK:** API 29 (Android 10)
- **Target SDK:** API 35 / 36

---

## 🛠 Building & Running

### Prerequisites
1. **Android Studio** Ladybug (2024.2+) or newer.
2. **JDK 17** configured in Android Studio Gradle settings.
3. An Android Device or Emulator running **Android 10 (API level 29)** or higher.

### Steps
1. **Clone the repository:**
   ```bash
   git clone https://github.com/alrz0mhmd/contentcontrolcenter.git
   cd contentcontrolcenter
   ```
2. **Build Debug APK:**
   ```bash
   ./gradlew :app:assembleDebug
   ```
3. **Install on Connected Device / Emulator:**
   ```bash
   ./gradlew :app:installDebug
   ```

---

## 📄 License & Attribution

Copyright © 2026 Content Control Center. All rights reserved.  
Developed following modern Android Clean Architecture guidelines.
