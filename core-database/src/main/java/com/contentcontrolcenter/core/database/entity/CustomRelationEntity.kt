package com.contentcontrolcenter.core.database.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "custom_relations",
    indices = [
        Index("sourceTableId"),
        Index("sourceRecordId"),
        Index("targetTableId"),
        Index("targetRecordId")
    ]
)
data class CustomRelationEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val sourceTableId: String,
    val sourceRecordId: String,
    val targetTableId: String,
    val targetRecordId: String,
    val relationType: String = "ONE_TO_MANY", // ONE_TO_ONE, ONE_TO_MANY, MANY_TO_MANY
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)
