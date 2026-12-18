package com.contentcontrolcenter.core.domain.model

import java.util.UUID

data class Content(
    val id: String = UUID.randomUUID().toString(),
    val projectId: String? = null,
    val title: String,
    val contentType: String = "Reel",
    val status: ContentWorkflowStage = ContentWorkflowStage.SCENARIO_READY,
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
    val hashtags: List<String> = emptyList(),
    val publishingNotes: String? = null,
    val assetLinks: List<String> = emptyList(),
    val filmingDate: String? = null,
    val filmingTime: String? = null,
    val shotList: List<String> = emptyList(),
    val equipmentList: List<String> = emptyList(),
    val equipmentRentalPrice: Double? = null,
    val editorNotes: String? = null,
    val revisions: List<String> = emptyList(),
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)
