package com.contentcontrolcenter.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.contentcontrolcenter.core.database.entity.ProjectEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProjectDao {
    @Query("SELECT * FROM projects WHERE deletedAt IS NULL ORDER BY updatedAt DESC")
    fun getAllActiveProjects(): Flow<List<ProjectEntity>>

    @Query("SELECT * FROM projects WHERE id = :id AND deletedAt IS NULL")
    suspend fun getProjectById(id: String): ProjectEntity?

    @Query("SELECT * FROM projects WHERE deletedAt IS NOT NULL ORDER BY deletedAt DESC")
    fun getDeletedProjects(): Flow<List<ProjectEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProject(project: ProjectEntity)

    @Update
    suspend fun updateProject(project: ProjectEntity)

    // Soft delete implementation
    @Query("UPDATE projects SET deletedAt = :timestamp WHERE id = :id")
    suspend fun softDeleteProject(id: String, timestamp: Long)

    // Restore from soft delete
    @Query("UPDATE projects SET deletedAt = NULL WHERE id = :id")
    suspend fun restoreProject(id: String)

    // Permanent hard delete
    @Query("DELETE FROM projects WHERE id = :id")
    suspend fun hardDeleteProject(id: String)

    @Query("DELETE FROM projects WHERE deletedAt IS NOT NULL")
    suspend fun purgeDeletedProjects()
}
