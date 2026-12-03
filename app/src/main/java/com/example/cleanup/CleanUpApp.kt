
package com.example.cleanup

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

@Composable
fun CleanUpApp() {

    var selectedScreen by remember {
        mutableIntStateOf(0)
    }

    val context = LocalContext.current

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
                0 -> HomeScreen()

                // Cleaning tasks screen
                1 -> TasksScreen()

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

                        Toast.makeText(
                            context,
                            "Task saved successfully!",
                            Toast.LENGTH_SHORT
                        ).show()

                        selectedScreen = 1
                    }
                )

            }
        }
    }
}
