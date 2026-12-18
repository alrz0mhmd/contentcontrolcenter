package com.contentcontrolcenter.core.database.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "documents",
    indices = [Index("projectId"), Index("fileId")]
)
data class DocumentEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val contentJson: String = "{}",
    val templateType: String = "CUSTOM", // SCRIPT_TEMPLATE, SHOTLIST_TEMPLATE, CONTRACT_TEMPLATE, CUSTOM
    val projectId: String? = null,
    val fileId: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)
