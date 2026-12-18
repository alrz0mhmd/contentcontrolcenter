package com.contentcontrolcenter.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "report_configs")
data class ReportConfigEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val reportType: String = "PROJECT_PROGRESS", // PROJECT_PROGRESS, FINANCIAL_SUMMARY, TASK_VELOCITY, CUSTOM
    val parametersJson: String = "{}",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)
