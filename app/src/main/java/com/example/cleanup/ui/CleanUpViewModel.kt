package com.example.cleanup.ui

import android.util.Log
import androidx.compose.foundation.MutatePriority
import androidx.lifecycle.ViewModel
import com.example.cleanup.ScheduledCleaningTask
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CleanUpViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CleanUpUiState())

    val uiState: StateFlow<CleanUpUiState> =
        _uiState.asStateFlow()

    private var nextTaskId = 1

    // Add a cleaning task
    fun addTask(
        title: String,
        room: String,
        day: String,
        time: String,
        scheduledDate: String,
        priority: String = "Medium"
    ) {
        val newTask = ScheduledCleaningTask(
            id = nextTaskId++,
            title = title,
            room = room,
            day = day,
            time = time,
            scheduledDate = scheduledDate,
            priority  = priority
        )

        _uiState.update { currentState ->
            currentState.copy(
                tasks = currentState.tasks + newTask
            )
        }

        Log.d("CleanUp", "Task added: $title")
        Log.d("CleanUp", "Priority: $priority")
    }

    // Update task completion
    fun setTaskCompleted(taskId: Int, completed: Boolean) {

        _uiState.update { currentState ->
            currentState.copy(
                completedTasks = if (completed) {
                    currentState.completedTasks + taskId
                } else {
                    currentState.completedTasks - taskId
                }
            )
        }
    }

    // Update dark mode
    fun setDarkMode(enabled: Boolean) {

        _uiState.update { currentState ->
            currentState.copy(
                darkModeEnabled = enabled
            )
        }
    }
}