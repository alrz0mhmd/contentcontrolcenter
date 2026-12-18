package com.contentcontrolcenter.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.contentcontrolcenter.core.database.dao.ContentDao
import com.contentcontrolcenter.core.database.dao.ProjectDao
import com.contentcontrolcenter.core.database.dao.ScenarioDao
import com.contentcontrolcenter.core.database.entity.CalendarEventEntity
import com.contentcontrolcenter.core.database.entity.ContactEntity
import com.contentcontrolcenter.core.database.entity.ContentEntity
import com.contentcontrolcenter.core.database.entity.ContentStageEntity
import com.contentcontrolcenter.core.database.entity.CustomRecordEntity
import com.contentcontrolcenter.core.database.entity.CustomRelationEntity
import com.contentcontrolcenter.core.database.entity.CustomTableEntity
import com.contentcontrolcenter.core.database.entity.DocumentEntity
import com.contentcontrolcenter.core.database.entity.FileMetadataEntity
import com.contentcontrolcenter.core.database.entity.FinanceRecordEntity
import com.contentcontrolcenter.core.database.entity.GoalEntity
import com.contentcontrolcenter.core.database.entity.NoteEntity
import com.contentcontrolcenter.core.database.entity.NotificationRuleEntity
import com.contentcontrolcenter.core.database.entity.ProjectEntity
import com.contentcontrolcenter.core.database.entity.ReportConfigEntity
import com.contentcontrolcenter.core.database.entity.ScenarioEntity
import com.contentcontrolcenter.core.database.entity.TaskEntity

@Database(
    entities = [
        ProjectEntity::class,
        ContentStageEntity::class,
        ContentEntity::class,
        ScenarioEntity::class,
        TaskEntity::class,
        FinanceRecordEntity::class,
        CalendarEventEntity::class,
        NoteEntity::class,
        ContactEntity::class,
        GoalEntity::class,
        FileMetadataEntity::class,
        CustomTableEntity::class,
        CustomRecordEntity::class,
        CustomRelationEntity::class,
        DocumentEntity::class,
        ReportConfigEntity::class,
        NotificationRuleEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun projectDao(): ProjectDao
    abstract fun contentDao(): ContentDao
    abstract fun scenarioDao(): ScenarioDao
}
