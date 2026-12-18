package com.contentcontrolcenter.core.domain.model

/**
 * Exact 8 stages of Content Workflow from the web specification.
 * Each stage represents a milestone with an exact completion percentage.
 */
enum class ContentWorkflowStage(
    val stageNumber: Int,
    val displayName: String,
    val progressPercentage: Double
) {
    SCENARIO_READY(1, "Scenario Ready", 12.5),
    SCRIPT_APPROVED(2, "Script Approved", 25.0),
    SHOT_LIST_READY(3, "Shot List Ready", 37.5),
    FILMING(4, "Filming", 50.0),
    EDITING(5, "Editing", 62.5),
    REVIEW(6, "Review", 75.0),
    APPROVED(7, "Approved", 87.5),
    PUBLISHED(8, "Published", 100.0);

    companion object {
        fun fromStageNumber(number: Int): ContentWorkflowStage {
            return entries.find { it.stageNumber == number } ?: SCENARIO_READY
        }

        fun fromName(name: String): ContentWorkflowStage {
            return entries.find { it.name.equals(name, ignoreCase = true) } ?: SCENARIO_READY
        }
    }
}
