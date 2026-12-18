package com.contentcontrolcenter.core.domain.model

import java.util.UUID

data class Scenario(
    val id: String = UUID.randomUUID().toString(),
    val projectId: String? = null,
    val contentId: String? = null,
    val title: String,
    val contentType: String = "Reel",
    val status: ContentWorkflowStage = ContentWorkflowStage.SCENARIO_READY,
    val progress: Double = 12.5,
    val hooks: List<String> = emptyList(),
    val mainScript: List<String> = emptyList(),
    val ctas: List<String> = emptyList(),
    val caption: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)
