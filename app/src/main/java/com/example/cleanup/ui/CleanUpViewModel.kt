package com.example.cleanup.ui

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import androidx.room.withTransaction
import com.example.cleanup.ScheduledCleaningTask
import com.example.cleanup.data.CleanUpDatabase
import com.example.cleanup.data.CleaningTaskEntity
import com.example.cleanup.data.GitHubCleaningTasksService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

class CleanUpViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val database = Room.databaseBuilder(
        application,
        CleanUpDatabase::class.java,
        "cleanup_database"
    ).build()

    private val taskDao = database.cleaningTaskDao()

    private val _uiState = MutableStateFlow(CleanUpUiState())

    val uiState: StateFlow<CleanUpUiState> =
        _uiState.asStateFlow()

    init {

        //observe tasks saved in Room Database
        viewModelScope.launch {

            taskDao.getAllTasks().collect { databaseTasks ->

                _uiState.update { currentState ->

                    currentState.copy(

                        tasks = databaseTasks.map { task ->

                            ScheduledCleaningTask(
                                id = task.id,
                                title = task.title,
                                room = task.room,
                                day = task.day,
                                time = task.time,
                                scheduledDate = task.scheduledDate,
                                priority = task.priority
                            )
                        },

                        completedTasks = databaseTasks
                            .filter { it.isCompleted }
                            .map { it.id }
                            .toSet()
                    )
                }
            }
        }

        //load sample tasks from GitHub
        viewModelScope.launch {
            loadMockTasks()
        }
    }

    private suspend fun loadMockTasks() {

        if (taskDao.getTaskCount() > 0) {
            return
        }

        try {

            val githubTasks =
                GitHubCleaningTasksService.api.getCleaningTasks()

            val mockTasks = githubTasks.map { task ->

                val taskDay = LocalDate
                    .parse(task.scheduledDate)
                    .dayOfWeek
                    .getDisplayName(
                        TextStyle.FULL,
                        Locale.ENGLISH
                    )

                CleaningTaskEntity(
                    title = task.title,
                    room = task.room,
                    day = taskDay,
                    time = "Not specified",
                    scheduledDate = task.scheduledDate,
                    priority = task.priority,
                    isCompleted = task.isCompleted
                )
            }

            //only inserting sample data
            database.withTransaction {

                if (taskDao.getTaskCount() == 0) {
                    taskDao.insertTasks(mockTasks)

                    Log.d(
                        "CleanUp",
                        "Loaded ${mockTasks.size} mock cleaning tasks"
                    )
                }
            }

        } catch (e: Exception) {

            Log.e(
                "CleanUp",
                "Failed to load mock tasks from GitHub",
                e
            )
        }
    }

    //adding a new cleaning task
    fun addTask(
        title: String,
        room: String,
        day: String,
        time: String,
        scheduledDate: String,
        priority: String = "Medium"
    ) {

        viewModelScope.launch {

            val newTask = CleaningTaskEntity(
                title = title,
                room = room,
                day = day,
                time = time,
                scheduledDate = scheduledDate,
                priority = priority,
                isCompleted = false
            )

            taskDao.insertTask(newTask)

            Log.d("CleanUp", "Task saved to Room: $title")
            Log.d("CleanUp", "Priority: $priority")
        }
    }

    //Save checkbox changes in room database
    fun setTaskCompleted(
        taskId: Int,
        completed: Boolean
    ) {

        viewModelScope.launch {

            taskDao.setTaskCompleted(
                taskId = taskId,
                completed = completed
            )

            Log.d(
                "CleanUp",
                "Task $taskId completed: $completed"
            )


        }
    }
    //delete a task
    fun deleteTask(taskId: Int) {

        viewModelScope.launch {

            taskDao.deleteTask(taskId)

            Log.d("CleanUp", "Task deleted: $taskId")
        }
    }

    //dark mode function
    fun setDarkMode(enabled: Boolean) {

        _uiState.update { currentState ->

            currentState.copy(
                darkModeEnabled = enabled
            )
        }
    }
}