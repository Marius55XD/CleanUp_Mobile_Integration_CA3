package com.example.cleanup.ui

import com.example.cleanup.ScheduledCleaningTask

data class CleanUpUiState(
    val tasks: List<ScheduledCleaningTask> = emptyList(),
    val completedTasks: Set<Int> = emptySet(),
    val darkModeEnabled: Boolean = false
)