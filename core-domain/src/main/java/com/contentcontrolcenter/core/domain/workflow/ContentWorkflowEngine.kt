package com.contentcontrolcenter.core.domain.workflow

import com.contentcontrolcenter.core.domain.model.ContentWorkflowStage

data class WorkflowState(
    val currentStage: ContentWorkflowStage,
    val progressPercentage: Double,
    val completedStageIndexes: Set<Int>
)

interface ContentWorkflowEngine {
    fun calculateProgress(completedStages: Set<Int>): Double
    fun getNextStage(currentStage: ContentWorkflowStage): ContentWorkflowStage?
    fun getPreviousStage(currentStage: ContentWorkflowStage): ContentWorkflowStage?
    fun canTransitionTo(currentStage: ContentWorkflowStage, targetStage: ContentWorkflowStage): Boolean
}
