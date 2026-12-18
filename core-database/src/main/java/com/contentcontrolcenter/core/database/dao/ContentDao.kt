package com.contentcontrolcenter.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.contentcontrolcenter.core.database.entity.ContentEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ContentDao {
    @Query("SELECT * FROM contents WHERE deletedAt IS NULL ORDER BY updatedAt DESC")
    fun getAllActiveContents(): Flow<List<ContentEntity>>

    @Query("SELECT * FROM contents WHERE id = :id AND deletedAt IS NULL")
    suspend fun getContentById(id: String): ContentEntity?

    @Query("SELECT * FROM contents WHERE projectId = :projectId AND deletedAt IS NULL ORDER BY updatedAt DESC")
    fun getContentsByProjectId(projectId: String): Flow<List<ContentEntity>>

    @Query("SELECT * FROM contents WHERE deletedAt IS NOT NULL ORDER BY deletedAt DESC")
    fun getDeletedContents(): Flow<List<ContentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContent(content: ContentEntity)

    @Update
    suspend fun updateContent(content: ContentEntity)

    @Query("UPDATE contents SET deletedAt = :timestamp WHERE id = :id")
    suspend fun softDeleteContent(id: String, timestamp: Long)

    @Query("UPDATE contents SET deletedAt = NULL WHERE id = :id")
    suspend fun restoreContent(id: String)

    @Query("DELETE FROM contents WHERE id = :id")
    suspend fun hardDeleteContent(id: String)
}
