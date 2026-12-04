package com.example.cleanup

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cleanup.ui.CleanUpViewModel
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.Date

@Composable
fun CleanUpApp(
    cleanUpViewModel: CleanUpViewModel = viewModel()
) {

    // Observe the shared state from the ViewModel
    val uiState by cleanUpViewModel.uiState
        .collectAsStateWithLifecycle()

    var selectedScreen by remember {
        mutableIntStateOf(0)
    }

    val context = LocalContext.current

    MaterialTheme(
        colorScheme = if (uiState.darkModeEnabled) {
            darkColorScheme()
        } else {
            lightColorScheme()
        }
    ) {

        Scaffold(
            bottomBar = {
                BottomNavigationBar(
                    selectedItem = selectedScreen,
                    onItemSelected = {
                        selectedScreen = it
                    }
                )
            }
        ) { innerPadding ->

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {

                when (selectedScreen) {

                    // Home screen
                    0 -> HomeScreen(
                        tasks = uiState.tasks,
                        completedTasks = uiState.completedTasks,
                        onTaskCompleted = { taskId, completed ->
                            cleanUpViewModel.setTaskCompleted(
                                taskId = taskId,
                                completed = completed
                            )
                        }
                    )

                    // Cleaning tasks screen
                    1 -> TasksScreen(
                        tasks = uiState.tasks,
                        completionTask = uiState.completedTasks,
                        onTaskCompleted = { taskId, completed ->
                            cleanUpViewModel.setTaskCompleted(
                                taskId = taskId,
                                completed = completed
                            )
                        }
                    )

                    // Add task screen
                    2 -> AddTaskScreen(
                        onBack = {
                            selectedScreen = 0
                        },

                        onSave = { name, description, room, date, priority ->

                            Log.d("CleanUp", "Task added: $name")
                            Log.d("CleanUp", "Room: $room")
                            Log.d("CleanUp", "Date: $date")
                            Log.d("CleanUp", "Priority: $priority")

                            // Convert the selected date into a weekday
                            val parsedDate = try {
                                if (date.isBlank()) {
                                    Date()
                                } else {
                                    SimpleDateFormat(
                                        "dd/MM/yyyy",
                                        Locale.ENGLISH
                                    ).parse(date)
                                }
                            } catch (e: Exception) {
                                null
                            }

                            if (parsedDate == null) {

                                Toast.makeText(
                                    context,
                                    "Please enter a valid date (dd/MM/yyyy)",
                                    Toast.LENGTH_SHORT
                                ).show()

                            } else {

                                val taskDay = SimpleDateFormat(
                                    "EEEE",
                                    Locale.ENGLISH
                                ).format(parsedDate)

                                // Store the full date for calendar filtering
                                val scheduledDate = SimpleDateFormat(
                                    "yyyy-MM-dd",
                                    Locale.ENGLISH
                                ).format(parsedDate)

                                cleanUpViewModel.addTask(
                                    title = name,
                                    room = room,
                                    day = taskDay,
                                    time = "Not specified",
                                    scheduledDate = scheduledDate
                                )

                                Log.d(
                                    "CleanUp",
                                    "Task saved. Total tasks: " +
                                            cleanUpViewModel.uiState.value.tasks.size
                                )

                                Toast.makeText(
                                    context,
                                    "Task saved successfully!",
                                    Toast.LENGTH_SHORT
                                ).show()

                                selectedScreen = 1
                            }
                        }
                    )

                    // Settings page
                    3 -> ProfileScreen(
                        darkModeEnabled = uiState.darkModeEnabled,
                        onDarkModeChange = { enabled ->
                            cleanUpViewModel.setDarkMode(enabled)
                        }
                    )
                }
            }
        }
    }
}