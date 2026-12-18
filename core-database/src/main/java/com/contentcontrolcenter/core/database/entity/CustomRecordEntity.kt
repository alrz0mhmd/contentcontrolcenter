package com.contentcontrolcenter.core.database.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "custom_records",
    foreignKeys = [
        ForeignKey(
            entity = CustomTableEntity::class,
            parentColumns = ["id"],
            childColumns = ["tableId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("tableId")]
)
data class CustomRecordEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val tableId: String,
    val dataJson: String, // Dynamic key-value attributes stored as JSON
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)
