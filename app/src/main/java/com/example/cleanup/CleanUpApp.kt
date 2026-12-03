
package com.example.cleanup

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.Date

@Composable
fun CleanUpApp() {

    var selectedScreen by remember {
        mutableIntStateOf(0)
    }

    var darkModeEnabled by remember {
        mutableStateOf(false)
    }

    val context = LocalContext.current

    // Store cleaning tasks in one shared list
    val tasks = remember {
        mutableStateListOf<ScheduledCleaningTask>()
    }

    // Store completed task IDs
    val completedTasks = remember {
        mutableStateListOf<Int>()
    }

    // Generate unique task IDs
    var nextTaskId by remember {
        mutableIntStateOf(1)
    }

    MaterialTheme(
        colorScheme = if (darkModeEnabled){
            darkColorScheme()
        }else{
            lightColorScheme()
        }
    ){
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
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
                    .background(MaterialTheme.colorScheme.background)
            ) {

                when (selectedScreen) {

                    // Home screen
                    0 -> HomeScreen()

                    // Cleaning tasks screen
                    1 -> TasksScreen(
                        tasks = tasks,
                        completionTask = completedTasks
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

                                // Create and store the new task
                                val newTask = ScheduledCleaningTask(
                                    id = nextTaskId++,
                                    title = name,
                                    room = room,
                                    day = taskDay,
                                    time = "Not specified"
                                )

                                tasks.add(newTask)

                                Log.d(
                                    "CleanUp",
                                    "Task saved. Total tasks: ${tasks.size}"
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
                    3 -> ProfileScreen (
                        darkModeEnabled = darkModeEnabled,
                        onDarkModeChange = {
                            darkModeEnabled = it
                        }
                    )
                }

            }
        }
    }

}

