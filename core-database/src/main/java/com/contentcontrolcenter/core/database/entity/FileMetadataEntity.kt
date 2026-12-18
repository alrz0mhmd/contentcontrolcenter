package com.contentcontrolcenter.core.database.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "file_metadata",
    indices = [Index("ownerId"), Index("ownerType")]
)
data class FileMetadataEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val originalName: String,
    val fileExtension: String,
    val mimeType: String,
    val relativePath: String,
    val sizeBytes: Long,
    val checksum: String, // SHA-256
    val ownerType: String, // PROJECT, TASK, NOTE, DOCUMENT, OTHER
    val ownerId: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)
