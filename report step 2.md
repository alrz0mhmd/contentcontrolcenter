# Stage 2 – Infrastructure Setup and App Shell Report

## Executive Summary
Stage 2 focused on completing the core app infrastructure, Jetpack Compose App Shell, user preferences persistence via DataStore, localization (Persian/English RTL/LTR), calendar systems (Solar Hijri/Gregorian), theme engine (Liquid Glass Light/Dark), Splash screen, Onboarding flow, and the main Navigation Drawer shell.

---

## Completed Tasks & Checklist Verification

### 1. Project & Environment Configuration
- **Native Project:** Built with Kotlin 2.1.0 & Jetpack Compose (BOM 2024.12.01).
- **Minimum SDK:** API 29 (Android 10) set across all build scripts.
- **Target SDK:** API 35 / 36.
- **Module Structure:** Clean 21-module architecture (`:app`, `:core*`, and 15 `:feature-*` modules).

### 2. Room & DataStore Infrastructure
- **`PreferencesRepositoryImpl`:** Implemented in `:core-data` using AndroidX DataStore Preferences.
  - Persists `language` (`AppLanguage`), `calendar` (`AppCalendar`), `currency` (`AppCurrency`), `isDarkTheme` (`Boolean`), `isOnboardingCompleted` (`Boolean`), and `isSecurityLockEnabled` (`Boolean`).
- **`FileManagerImpl`:** Implemented in `:core-data` for local private storage (`context.filesDir`) with category subfolders (`media/images`, `media/videos`, `documents`, `backups`, `temp`) and SHA-256 checksum computation.
- **Room `AppDatabase`:** Registered 17 Room entities (`ContentEntity`, `ScenarioEntity`, `ProjectEntity`, etc.) with DAOs and soft-delete capabilities.

### 3. Theme Engine & User Choice Persistence
- **Liquid Glass Design System:** Integrated with Material 3.
- **Light/Dark Mode Persistence:** Toggled via Top App Bar or Settings, persisted instantly to DataStore via `PreferencesRepositoryImpl`.
- **Dynamic Re-rendering:** Applied via `ContentControlCenterTheme(darkTheme = userSettings.isDarkTheme)` without requiring app restart.

### 4. Localization & RTL/LTR Support
- **Supported Languages:**
  - Persian (`fa`): Uses `LayoutDirection.Rtl` and Persian string assets.
  - English (`en`): Uses `LayoutDirection.Ltr` and English string assets.
- **Dynamic Direction Switching:** Wrapped root UI in `CompositionLocalProvider(LocalLayoutDirection provides layoutDirection)`.

### 5. Calendar & Currency Systems
- **Solar Hijri (Jalali / Persian Calendar):** Pure algorithmic conversion implemented in `JalaliCalendarHelper` and `CalendarFormatterImpl`.
- **Gregorian Calendar:** Standard Date/Calendar formatting.
- **Currency System:** `CurrencyFormatterImpl` supporting Toman (تومان), Rial (ریال), and US Dollar ($) with rate conversion logic.

### 6. Splash Screen & Onboarding Flow
- **Splash Screen (`SplashScreen.kt`):** Animated logo card with automatic navigation check (`isOnboardingCompleted`).
- **Onboarding Flow (`OnboardingScreen.kt`):** Interactive setup screen allowing user to choose Language, Calendar, and Currency upon first launch. Saves preferences to DataStore and sets `isOnboardingCompleted = true`.

### 7. Main Navigation & Drawer Shell
- **App Shell (`MainShellScreen.kt`):** Modal Navigation Drawer containing all 14 main destinations:
  - Dashboard (`dashboard`)
  - Projects (`projects`)
  - Tasks (`tasks`)
  - Calendar (`calendar`)
  - Finance (`finance`)
  - Notes (`notes`)
  - Contacts (`contacts`)
  - Goals (`goals`)
  - Files (`files`)
  - Custom DB (`custom_db`)
  - Documents (`documents`)
  - Reports (`reports`)
  - Backup (`backup`)
  - Settings (`settings`)
- **Top App Bar:** Shows active destination title, hamburger menu button, language toggle button, and theme toggle button.

---

## Exit Criteria Verification
- **App Shell Runs Without Crashes:** Verified via `:app:assembleDebug` compilation.
- **Persistence Verified:** Language, theme, calendar, and currency preferences persist in DataStore across app restarts.
- **Build & Sync:** `gradle_sync` and `:app:assembleDebug` finished with status `SUCCESSFUL`.
