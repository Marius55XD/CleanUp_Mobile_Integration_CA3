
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
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.cleanup.ui.CleanUpViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun CleanUpApp(
    cleanUpViewModel: CleanUpViewModel = viewModel()
) {

    // Observe shared state from the ViewModel
    val uiState by cleanUpViewModel.uiState
        .collectAsStateWithLifecycle()

    // Create navigation controller
    val navController = rememberNavController()

    val context = LocalContext.current

    // Observe the current navigation destination
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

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
                    currentRoute = currentRoute,
                    onItemSelected = { route ->

                        navController.navigate(route) {

                            // Return to the main navigation destination
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }

                            // Avoid creating duplicate destinations
                            launchSingleTop = true

                            // Restore previous screen state
                            restoreState = true
                        }
                    }
                )
            }
        ) { innerPadding ->

            // Navigation graph
            NavHost(
                navController = navController,
                startDestination = "home",
                modifier = Modifier.padding(innerPadding)
            ) {

                // Home Screen
                composable("home") {

                    HomeScreen(
                        tasks = uiState.tasks,
                        completedTasks = uiState.completedTasks,
                        onTaskCompleted = { taskId, completed ->

                            cleanUpViewModel.setTaskCompleted(
                                taskId = taskId,
                                completed = completed
                            )
                        }
                    )
                }

                // Tasks Screen
                composable("tasks") {

                    TasksScreen(
                        tasks = uiState.tasks,
                        completionTask = uiState.completedTasks,

                        onTaskCompleted = { taskId, completed ->
                            cleanUpViewModel.setTaskCompleted(taskId, completed)
                        },

                        onDeleteTask = { taskId ->
                            cleanUpViewModel.deleteTask(taskId)
                        }
                    )
                }

                // Add Task Screen
                composable("add_task") {

                    AddTaskScreen(
                        onBack = {
                            navController.popBackStack()
                        },

                        onSave = { name, description, room, date, priority ->

                            Log.d("CleanUp", "Task added: $name")
                            Log.d("CleanUp", "Room: $room")
                            Log.d("CleanUp", "Date: $date")
                            Log.d("CleanUp", "Priority: $priority")

                            // Convert selected date into a weekday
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

                                // Store full date
                                val scheduledDate = SimpleDateFormat(
                                    "yyyy-MM-dd",
                                    Locale.ENGLISH
                                ).format(parsedDate)

                                cleanUpViewModel.addTask(
                                    title = name,
                                    room = room,
                                    day = taskDay,
                                    time = "Not specified",
                                    scheduledDate = scheduledDate,
                                    priority = priority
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

                                // Navigate to Tasks screen
                                navController.navigate("tasks") {
                                    popUpTo("home")
                                }
                            }
                        }
                    )
                }

                // Settings Screen
                composable("settings") {

                    ProfileScreen(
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
