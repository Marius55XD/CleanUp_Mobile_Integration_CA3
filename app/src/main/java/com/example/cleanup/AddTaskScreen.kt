package com.example.cleanup

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight

@Composable
fun AddTaskScreen(
    onBack: () -> Unit,
    onSave: (String, String, String, String, String) -> Unit
) {

    var taskName by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var selectedRoom by remember { mutableStateOf("Kitchen") }
    var scheduledDate by remember { mutableStateOf("") }
    var selectedPriority by remember { mutableStateOf("Medium") }

    var roomExpanded by remember { mutableStateOf(false) }

    val rooms = listOf(
        "Kitchen",
        "Bedroom",
        "Bathroom",
        "Living Room",
        "Hallway",
        "Other"
    )

    val primaryGreen = Color(0xFF559B83)
    val darkText = Color(0xFF293B34)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        // Back button
        TextButton(
            onClick = onBack
        ) {
            Text(
                text = "< Back",
                color = primaryGreen
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Screen heading
        Text(
            text = "Add Cleaning Task",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = darkText
        )

        Text(
            text = "Organise your household cleaning.",
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Task name
        Text(
            text = "Task Name",
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = taskName,
            onValueChange = { taskName = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("e.g. Clean kitchen counters")
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Description
        Text(
            text = "Description",
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Enter task details...")
            },
            minLines = 3,
            maxLines = 4
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Room selection
        Text(
            text = "Select Room",
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Box {
            OutlinedButton(
                onClick = { roomExpanded = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = selectedRoom,
                    color = darkText
                )
            }

            DropdownMenu(
                expanded = roomExpanded,
                onDismissRequest = {
                    roomExpanded = false
                }
            ) {
                rooms.forEach { room ->
                    DropdownMenuItem(
                        text = { Text(room) },
                        onClick = {
                            selectedRoom = room
                            roomExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Scheduled date
        Text(
            text = "Scheduled Date",
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = scheduledDate,
            onValueChange = { scheduledDate = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("e.g. 02/12/2026")
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Priority selection
        Text(
            text = "Priority",
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            listOf("Low", "Medium", "High").forEach { priority ->

                FilterChip(
                    selected = selectedPriority == priority,
                    onClick = {
                        selectedPriority = priority
                    },
                    label = {
                        Text(priority)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Save button
        Button(
            onClick = {
                if (taskName.isNotBlank()) {
                    onSave(
                        taskName.trim(),
                        description.trim(),
                        selectedRoom,
                        scheduledDate,
                        selectedPriority
                    )
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = primaryGreen
            ),
            enabled = taskName.isNotBlank()
        ) {
            Text("Save Task")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Cancel button
        OutlinedButton(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text("Cancel")
        }
    }
}


