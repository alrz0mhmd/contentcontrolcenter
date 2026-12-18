package com.contentcontrolcenter.core.database.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "scenarios",
    indices = [
        Index("projectId"),
        Index("contentId")
    ]
)
data class ScenarioEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val projectId: String? = null,
    val contentId: String? = null,
    val title: String,
    val contentType: String = "Reel",
    val status: String = "SCENARIO_READY",
    val progress: Double = 12.5,
    val hooksJson: String = "[]",
    val mainScriptJson: String = "[]",
    val ctasJson: String = "[]",
    val caption: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)
