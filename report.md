# Stage 1 – Architecture Design & Technical Planning Report
**Project Name:** Content Control Center  
**Package Name:** `com.contentcontrolcenter.app`  
**Target SDK:** 35 / 36 | **Min SDK:** 29 (Android 10)  
**Architecture Style:** Clean Architecture + Offline-First Multi-Module Jetpack Compose  

---

## 1. Executive Summary & Modular Architecture

The **Content Control Center** has been designed as a highly scalable, offline-first multi-module Android application. The codebase strictly enforces separation of concerns across 21 fully decoupled Gradle subprojects.

### 1.1 Module Inventory (21 Modules)

#### Core Infrastructure Modules
- `:app` – Application entry point, Hilt/DI graph container, root navigation host.
- `:core` – Dispatchers, Result wrappers, common utilities, base models.
- `:core-ui` – Liquid Glass Design System, Compose theme, brand tokens, reusable glass components.
- `:core-domain` – Enterprise domain models (`Content`, `Scenario`, `Project`, etc.), core use cases, system contracts (security, backup, i18n, storage).
- `:core-data` – Repositories, DataStore preferences, local file storage manager, ZIP backup manager.
- `:core-database` – Room database engine (`AppDatabase`), 17 Room entities (`ContentEntity`, `ScenarioEntity`, etc.), DAOs, type converters, migration scripts.

#### Feature Modules (15 Feature Modules)
- `:feature-projects` – Project management and 8-stage Content Workflow execution.
- `:feature-tasks` – Task management, formula evaluation, priority & status tracking.
- `:feature-calendar` – Solar Hijri / Gregorian event management & reminders.
- `:feature-finance` – Income/Expense logging, currency handling (Rial, Toman, Dollar).
- `:feature-notes` – Rich text notes, tagging, folder hierarchy.
- `:feature-contacts` – Contact directory, role mapping, project assignments.
- `:feature-goals` – Target achievement tracking & progress metrics.
- `:feature-files` – Private file explorer, media preview, attachment association.
- `:feature-backup` – Local ZIP backup creation, checksum validation, restoration.
- `:feature-notifications` – Scheduled reminders & deadline alert triggers.
- `:feature-settings` – App preferences (Language, Calendar, Currency, Theme).
- `:feature-security` – Security contracts & App Lock interface preparation.
- `:feature-custom-db` – Dynamic user-defined tables, custom fields, relations & rollups.
- `:feature-documents` – Document template generator (Scripts, Shotlists, Contracts).
- `:feature-reports` – Analytics, progress reports & financial summary generation.

### 1.2 Module Dependency Rules
1. **Feature Decoupling:** No feature module may depend on any other feature module.
2. **Core Access:** Feature modules may ONLY depend on `core*` modules (`:core`, `:core-ui`, `:core-domain`, `:core-data`, `:core-database`).
3. **Internal Layering:** Each feature module contains internal packages structured into `presentation`, `domain`, and `data` layers.
4. **App Composition:** `:app` depends on all `core*` and feature modules to assemble navigation graphs.

```
                   +------------------------+
                   |          :app          |
                   +-----------+------------+
                               |
       +-----------------------+-----------------------+
       |                                               |
+------v--------------+                     +----------v-----------+
| :feature-projects   |                     | :feature-calendar    |
| (and all features)  |                     | ... (15 features)    |
+------+--------------+                     +----------+-----------+
       |                                               |
       +-----------------------+-----------------------+
                               |
+------v-----------------------v-----------------------v-----------+
|                           :core*                                 |
|  (:core, :core-ui, :core-domain, :core-data, :core-database)     |
+------------------------------------------------------------------+
```

---

## 2. Data Model & Storage Design

### 2.1 Primary Key Policy (UUID v4)
- All main entities use client-side generated **UUID v4 strings** (`UUID.randomUUID().toString()`) as primary keys.
- Client-side UUID generation allows immediate offline entity creation and relationship linking prior to database persistence.

### 2.2 Soft Delete Policy
- Every database table includes a nullable timestamp column: `deletedAt: Long? = null`.
- Active queries strictly filter `WHERE deletedAt IS NULL`.
- Deleted items remain in the database until explicitly restored (`UPDATE SET deletedAt = NULL`) or permanently purged (`DELETE WHERE deletedAt IS NOT NULL`).

### 2.3 Expanded Content & Scenario Architecture

The architecture includes a comprehensive **Content + Scenario** relational model restoring all rich fields from the web version specification:

#### **Content Domain Model & `ContentEntity` (`contents` table)**
- `id`: String (PK, UUID)
- `projectId`: String? (FK -> `projects.id`)
- `title`: String
- `contentType`: String (default: `"Reel"`)
- `status`: String (8-stage Content Workflow: `SCENARIO_READY` .. `PUBLISHED`)
- `progress`: Double (0.0 .. 100.0)
- `deadline`: Long?, `publishDate`: String?, `publishTime`: String?
- `calendarStatus`: String?
- `scenarioId`: String? (Optional link to `scenarios.id`)
- `goal`: String?, `platform`: String?, `audience`: String?, `contentPillar`: String?, `speaker`: String?, `coverText`: String?
- `hashtagsJson`: String (JSON list of hashtags)
- `publishingNotes`: String?
- `assetLinksJson`: String (JSON list of asset links)
- `filmingDate`: String?, `filmingTime`: String?
- `shotListJson`: String (JSON list of shot items)
- `equipmentListJson`: String (JSON list of equipment)
- `equipmentRentalPrice`: Double?
- `editorNotes`: String?
- `revisionsJson`: String (JSON list of revisions)
- `createdAt`: Long, `updatedAt`: Long, `deletedAt`: Long?

#### **Scenario Domain Model & `ScenarioEntity` (`scenarios` table)**
- `id`: String (PK, UUID)
- `projectId`: String? (FK -> `projects.id`)
- `contentId`: String? (Optional link to `contents.id`)
- `title`: String
- `contentType`: String (default: `"Reel"`)
- `status`: String (8-stage Content Workflow)
- `progress`: Double (0.0 .. 100.0)
- `hooksJson`: String (JSON list of script hooks)
- `mainScriptJson`: String (JSON list of script paragraphs)
- `ctasJson`: String (JSON list of Calls To Action)
- `caption`: String?
- `createdAt`: Long, `updatedAt`: Long, `deletedAt`: Long?

### 2.4 Complete Room Database Schema (17 Entities)

1. **`ProjectEntity` (`projects`)**
2. **`ContentStageEntity` (`content_stages`)**
3. **`ContentEntity` (`contents`)** – Expanded rich content model
4. **`ScenarioEntity` (`scenarios`)** – Dedicated scenario & script model
5. **`TaskEntity` (`tasks`)**
6. **`FinanceRecordEntity` (`finance_records`)**
7. **`CalendarEventEntity` (`calendar_events`)**
8. **`NoteEntity` (`notes`)**
9. **`ContactEntity` (`contacts`)**
10. **`GoalEntity` (`goals`)**
11. **`FileMetadataEntity` (`file_metadata`)**
12. **`CustomTableEntity` (`custom_tables`)**
13. **`CustomRecordEntity` (`custom_records`)**
14. **`CustomRelationEntity` (`custom_relations`)**
15. **`DocumentEntity` (`documents`)**
16. **`ReportConfigEntity` (`report_configs`)**
17. **`NotificationRuleEntity` (`notification_rules`)**

---

## 3. Content Workflow Engine Specification

The project implements the exact 8-stage Content Workflow defined in the web specifications:

| Stage # | Stage Name | Milestone Progress | Description |
|---|---|---|---|
| 1 | **Scenario Ready** | `12.5%` | Initial content scenario and concept finalized. |
| 2 | **Script Approved** | `25.0%` | Complete script written and approved. |
| 3 | **Shot List Ready** | `37.5%` | Camera angles, scene list, and storyboard ready. |
| 4 | **Filming** | `50.0%` | Active video/audio recording phase. |
| 5 | **Editing** | `62.5%` | Post-production rough cut & assembly. |
| 6 | **Review** | `75.0%` | Director/client feedback & final adjustments. |
| 7 | **Approved** | `87.5%` | Final rendering approved for release. |
| 8 | **Published** | `100.0%` | Content distributed to target platforms. |

---

## 4. Local File Storage Strategy

- **Storage Location:** Fully contained inside the app's private storage directory (`context.filesDir`). No external public storage permissions required.
- **Directory Structure:**
  - `files/media/images/` – Project photos, avatars, thumbnails.
  - `files/media/videos/` – Video draft attachments.
  - `files/documents/` – PDF exports, script templates.
  - `files/backups/` – Generated ZIP backup archives.
  - `files/temp/` – Temporary processing directory.
- **Metadata Separation:** Physical files reside on disk; metadata (filename, relative path, MIME type, size, SHA-256 checksum) is indexed in Room (`FileMetadataEntity`).

---

## 5. Backup & Recovery Format

- **Format:** Standard compressed `.zip` archive containing `manifest.json`, `data.json`, and `files/`.
- **Atomic Operation:** Backup is written to a temporary `.tmp` file and renamed to `.zip` upon verification.
- **Encryption Contract:** `BackupManager` interface supports optional AES-256 password protection for backup files.

---

## 6. Language, Calendar, and Currency Strategy

All user preferences are stored in Jetpack DataStore Preferences (`UserSettings`).
- **Language:** Persian (`fa`, RTL) / English (`en`, LTR).
- **Calendar System:** Solar Hijri (Jalali, خورشیدی) / Gregorian (میلادی).
- **Currency System:** Toman (تومان) / Rial (ریال) / Dollar ($).

---

## 7. Security Architecture (Interface Path)

In accordance with Version 1 requirements, security contracts are defined in `:core-domain` (`SecurityManager`, `BiometricAuthManager`, `AppLockManager`, `EncryptionManager`) without implementing PIN/Biometric lock UI in v1.

---

## 8. Liquid Glass Design System

- **Brand Primary:** `#4F46E5` (Dark: `#818CF8`)
- **Brand Accent:** `#F59E0B` (Dark: `#FBBF24`)
- **Reusables in `:core-ui`:** `LiquidGlassCard`, `LiquidGlassButton`, `LiquidGlassTextField`, `LiquidGlassChip`.

---

## 9. Verification & Build Confirmation

- **Gradle Sync Status:** `SUCCESSFUL`
- **Full Module Build (`:app:assembleDebug`):** `BUILD FINISHED SUCCESSFULLY`
- **Multi-Module Count Verified:** `21 / 21 Modules Active`
