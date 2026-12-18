package com.contentcontrolcenter.core.database.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "finance_records",
    indices = [Index("projectId"), Index("taskId"), Index("date")]
)
data class FinanceRecordEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val amount: Double,
    val type: String, // INCOME, EXPENSE
    val category: String,
    val currency: String = "TOMAN", // RIAL, TOMAN, DOLLAR
    val date: Long = System.currentTimeMillis(),
    val projectId: String? = null,
    val taskId: String? = null,
    val notes: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val deletedAt: Long? = null
)
