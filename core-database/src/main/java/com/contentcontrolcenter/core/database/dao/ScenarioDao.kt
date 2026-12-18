package com.contentcontrolcenter.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.contentcontrolcenter.core.database.entity.ScenarioEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ScenarioDao {
    @Query("SELECT * FROM scenarios WHERE deletedAt IS NULL ORDER BY updatedAt DESC")
    fun getAllActiveScenarios(): Flow<List<ScenarioEntity>>

    @Query("SELECT * FROM scenarios WHERE id = :id AND deletedAt IS NULL")
    suspend fun getScenarioById(id: String): ScenarioEntity?

    @Query("SELECT * FROM scenarios WHERE projectId = :projectId AND deletedAt IS NULL ORDER BY updatedAt DESC")
    fun getScenariosByProjectId(projectId: String): Flow<List<ScenarioEntity>>

    @Query("SELECT * FROM scenarios WHERE contentId = :contentId AND deletedAt IS NULL LIMIT 1")
    suspend fun getScenarioByContentId(contentId: String): ScenarioEntity?

    @Query("SELECT * FROM scenarios WHERE deletedAt IS NOT NULL ORDER BY deletedAt DESC")
    fun getDeletedScenarios(): Flow<List<ScenarioEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertScenario(scenario: ScenarioEntity)

    @Update
    suspend fun updateScenario(scenario: ScenarioEntity)

    @Query("UPDATE scenarios SET deletedAt = :timestamp WHERE id = :id")
    suspend fun softDeleteScenario(id: String, timestamp: Long)

    @Query("UPDATE scenarios SET deletedAt = NULL WHERE id = :id")
    suspend fun restoreScenario(id: String)

    @Query("DELETE FROM scenarios WHERE id = :id")
    suspend fun hardDeleteScenario(id: String)
}
