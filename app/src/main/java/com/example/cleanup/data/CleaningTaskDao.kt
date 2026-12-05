package com.example.cleanup.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CleaningTaskDao {

    @Query("SELECT * FROM cleaning_tasks ORDER BY scheduledDate, id")
    fun getAllTasks(): Flow<List<CleaningTaskEntity>>

    @Query("SELECT COUNT(*) FROM cleaning_tasks")
    suspend fun getTaskCount(): Int

    @Insert
    suspend fun insertTask(task: CleaningTaskEntity)

    @Insert
    suspend fun insertTasks(tasks: List<CleaningTaskEntity>)

    @Query(
        "UPDATE cleaning_tasks SET isCompleted = :completed WHERE id = :taskId"
    )

    suspend fun setTaskCompleted(
        taskId: Int,
        completed: Boolean
    )

    @Query("DELETE FROM cleaning_tasks WHERE id = :taskId")
    suspend fun deleteTask(taskId: Int)
}