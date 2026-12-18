package com.contentcontrolcenter.core.domain.backup

import java.io.File

data class BackupManifest(
    val version: Int = 1,
    val appVersionName: String = "1.0",
    val createdAt: Long = System.currentTimeMillis(),
    val isEncrypted: Boolean = false,
    val checksum: String = "",
    val databaseSchemaVersion: Int = 1,
    val totalFilesCount: Int = 0,
    val totalDatabaseRecordsCount: Int = 0,
    val entityCounts: Map<String, Int> = emptyMap()
)

sealed interface BackupResult {
    data class Success(val backupFile: File, val manifest: BackupManifest) : BackupResult
    data class Error(val message: String, val cause: Throwable? = null) : BackupResult
}

sealed interface RestoreResult {
    data class Success(val manifest: BackupManifest, val restoredRecords: Int, val restoredFiles: Int) : RestoreResult
    data class Error(val message: String, val cause: Throwable? = null) : RestoreResult
}

interface BackupManager {
    suspend fun createBackup(targetZipFile: File, encryptPassword: String? = null): BackupResult
    suspend fun restoreBackup(backupZipFile: File, decryptPassword: String? = null): RestoreResult
    suspend fun validateBackupFile(backupZipFile: File): BackupManifest?
}
