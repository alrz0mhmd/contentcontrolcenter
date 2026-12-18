package com.contentcontrolcenter.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "notification_rules")
data class NotificationRuleEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val triggerType: String, // DEADLINE_APPROACHING, TASK_DUE, CONTENT_STAGE_CHANGE, CUSTOM
    val triggerTimeMillis: Long,
    val targetType: String = "PROJECT",
    val targetId: String = "",
    val isEnabled: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)
