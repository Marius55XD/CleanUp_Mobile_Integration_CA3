package com.example.cleanup.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [CleaningTaskEntity::class],
    version = 1,
    exportSchema = false
)
abstract class CleanUpDatabase : RoomDatabase() {

    abstract fun cleaningTaskDao(): CleaningTaskDao
}