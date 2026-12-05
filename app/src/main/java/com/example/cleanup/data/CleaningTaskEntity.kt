package com.example.cleanup.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cleaning_tasks")
data class CleaningTaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val room: String,
    val day: String,
    val time: String,
    val scheduledDate: String,
    val priority: String,
    val isCompleted: Boolean = false
)