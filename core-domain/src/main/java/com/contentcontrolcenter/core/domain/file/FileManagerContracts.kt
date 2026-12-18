package com.contentcontrolcenter.core.domain.file

import java.io.File
import java.io.InputStream

enum class StorageCategory(val subfolder: String) {
    IMAGES("media/images"),
    VIDEOS("media/videos"),
    DOCUMENTS("documents"),
    BACKUPS("backups"),
    TEMP("temp")
}

data class StoredFileInfo(
    val id: String,
    val originalName: String,
    val relativePath: String,
    val absolutePath: String,
    val sizeBytes: Long,
    val checksum: String,
    val mimeType: String
)

interface FileManager {
    suspend fun saveFile(inputStream: InputStream, originalName: String, category: StorageCategory, ownerId: String?, ownerType: String): StoredFileInfo
    suspend fun getFile(relativePath: String): File?
    suspend fun deleteFile(relativePath: String): Boolean
    suspend fun computeChecksum(file: File): String
    suspend fun calculateTotalStorageUsed(): Long
    suspend fun cleanOrphanedFiles(knownRelativePaths: List<String>): Int
}
