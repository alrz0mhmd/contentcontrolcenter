package com.contentcontrolcenter.core.database.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "tasks",
    foreignKeys = [
        ForeignKey(
            entity = ProjectEntity::class,
            parentColumns = ["id"],
            childColumns = ["projectId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index("projectId"), Index("assignedContactId")]
)
data class TaskEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val projectId: String? = null,
    val title: String,
    val description: String? = null,
    val status: String = "TODO", // TODO, IN_PROGRESS, DONE, BLOCKED
    val priority: String = "MEDIUM", // LOW, MEDIUM, HIGH, URGENT
    val dueDate: Long? = null,
    val estimatedHours: Double? = null,
    val actualHours: Double? = null,
    val assignedContactId: String? = null,
    val formulaExpression: String? = null,
    val rollupConfigJson: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)
