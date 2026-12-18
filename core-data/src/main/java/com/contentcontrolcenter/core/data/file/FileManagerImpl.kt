package com.contentcontrolcenter.core.data.file

import android.content.Context
import com.contentcontrolcenter.core.domain.file.FileManager
import com.contentcontrolcenter.core.domain.file.StorageCategory
import com.contentcontrolcenter.core.domain.file.StoredFileInfo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.InputStream
import java.security.MessageDigest
import java.util.UUID

class FileManagerImpl(private val context: Context) : FileManager {

    override suspend fun saveFile(
        inputStream: InputStream,
        originalName: String,
        category: StorageCategory,
        ownerId: String?,
        ownerType: String
    ): StoredFileInfo = withContext(Dispatchers.IO) {
        val fileId = UUID.randomUUID().toString()
        val extension = originalName.substringAfterLast('.', "")
        val targetDir = File(context.filesDir, category.subfolder)
        if (!targetDir.exists()) {
            targetDir.mkdirs()
        }

        val storedFileName = if (extension.isNotEmpty()) "$fileId.$extension" else fileId
        val targetFile = File(targetDir, storedFileName)

        targetFile.outputStream().use { output ->
            inputStream.copyTo(output)
        }

        val relativePath = "${category.subfolder}/$storedFileName"
        val checksum = computeChecksum(targetFile)
        val mimeType = getMimeType(extension)

        StoredFileInfo(
            id = fileId,
            originalName = originalName,
            relativePath = relativePath,
            absolutePath = targetFile.absolutePath,
            sizeBytes = targetFile.length(),
            checksum = checksum,
            mimeType = mimeType
        )
    }

    override suspend fun getFile(relativePath: String): File? = withContext(Dispatchers.IO) {
        val file = File(context.filesDir, relativePath)
        if (file.exists()) file else null
    }

    override suspend fun deleteFile(relativePath: String): Boolean = withContext(Dispatchers.IO) {
        val file = File(context.filesDir, relativePath)
        if (file.exists()) file.delete() else false
    }

    override suspend fun computeChecksum(file: File): String = withContext(Dispatchers.IO) {
        val digest = MessageDigest.getInstance("SHA-256")
        file.inputStream().use { input ->
            val buffer = ByteArray(8192)
            var bytesRead: Int
            while (input.read(buffer).also { bytesRead = it } != -1) {
                digest.update(buffer, 0, bytesRead)
            }
        }
        digest.digest().joinToString("") { "%02x".format(it) }
    }

    override suspend fun calculateTotalStorageUsed(): Long = withContext(Dispatchers.IO) {
        context.filesDir.walkTopDown().filter { it.isFile }.sumOf { it.length() }
    }

    override suspend fun cleanOrphanedFiles(knownRelativePaths: List<String>): Int = withContext(Dispatchers.IO) {
        val knownSet = knownRelativePaths.toSet()
        var deletedCount = 0
        context.filesDir.walkTopDown().filter { it.isFile }.forEach { file ->
            val relPath = file.relativeTo(context.filesDir).path.replace('\\', '/')
            if (!knownSet.contains(relPath) && !relPath.startsWith("datastore")) {
                if (file.delete()) {
                    deletedCount++
                }
            }
        }
        deletedCount
    }

    private fun getMimeType(extension: String): String {
        return when (extension.lowercase()) {
            "jpg", "jpeg" -> "image/jpeg"
            "png" -> "image/png"
            "webp" -> "image/webp"
            "mp4" -> "video/mp4"
            "pdf" -> "application/pdf"
            "json" -> "application/json"
            "zip" -> "application/zip"
            else -> "application/octet-stream"
        }
    }
}
