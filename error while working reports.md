# Error While Working Reports

## Error 1: Biometric AAR Metadata Check Failure
- **Description**: `androidx.biometric:biometric:1.4.0` requires `compileSdk` version 36.1 or later, while `:app` was compiled against `android-36`.
- **Location**: `gradle/libs.versions.toml` (`biometric = "1.4.0"`).
- **Proposed Fix**: Change `biometric` version in `libs.versions.toml` from `"1.4.0"` to `"1.1.0"` (stable release compatible with SDK 35/36).

## Error 2: Room KSP "unexpected jvm signature V"
- **Description**: `:core-database:kspDebugKotlin` failed with `java.lang.IllegalStateException: unexpected jvm signature V`.
- **Location**: `ProjectDao.kt` in `:core-database`.
- **Cause**: Room DAO function `softDeleteProject(id: String, timestamp: Long = System.currentTimeMillis())` contained a default parameter value in the interface declaration, which generates synthetic Kotlin default methods with `V` signature incompatible with Room KSP processing.
- **Proposed Fix**: Remove default argument from `ProjectDao` parameter: `softDeleteProject(id: String, timestamp: Long)`.
