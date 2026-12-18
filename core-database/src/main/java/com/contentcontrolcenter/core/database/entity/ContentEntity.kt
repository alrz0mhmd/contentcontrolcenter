package com.contentcontrolcenter.core.database.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "contents",
    indices = [
        Index("projectId"),
        Index("scenarioId"),
        Index("status")
    ]
)
data class ContentEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val projectId: String? = null,
    val title: String,
    val contentType: String = "Reel",
    val status: String = "SCENARIO_READY",
    val progress: Double = 12.5,
    val deadline: Long? = null,
    val publishDate: String? = null,
    val publishTime: String? = null,
    val calendarStatus: String? = null,
    val scenarioId: String? = null,
    val goal: String? = null,
    val platform: String? = null,
    val audience: String? = null,
    val contentPillar: String? = null,
    val speaker: String? = null,
    val coverText: String? = null,
    val hashtagsJson: String = "[]",
    val publishingNotes: String? = null,
    val assetLinksJson: String = "[]",
    val filmingDate: String? = null,
    val filmingTime: String? = null,
    val shotListJson: String = "[]",
    val equipmentListJson: String = "[]",
    val equipmentRentalPrice: Double? = null,
    val editorNotes: String? = null,
    val revisionsJson: String = "[]",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)
