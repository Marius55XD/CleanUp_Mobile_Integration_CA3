package com.example.cleanup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete

//Cleaning task data
data class ScheduledCleaningTask(
    val id: Int,
    val title: String,
    val room: String,
    val day: String,
    val time: String,
    val scheduledDate: String = "",
    val priority: String = "Medium"
)

private val Green = Color(0xFF559B83)

@Composable
fun TasksScreen(
    tasks: List<ScheduledCleaningTask>,
    completionTask: Set<Int>,
    onTaskCompleted: (Int, Boolean) -> Unit,
    onDeleteTask: (Int) -> Unit
) {

    val days = listOf(
        "Monday",
        "Tuesday",
        "Wednesday",
        "Thursday",
        "Friday",
        "Saturday",
        "Sunday"
    )
    var taskToDelete by remember {
        mutableStateOf<ScheduledCleaningTask?>(null)
    }

    // Calculate the Monday of the current week
    val weekStart = remember {
        Calendar.getInstance().apply {
            val currentDay = get(Calendar.DAY_OF_WEEK)

            val difference =
                (currentDay - Calendar.MONDAY + 7) % 7

            add(Calendar.DAY_OF_MONTH, -difference)

            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
    }

    //Calculate the date for each weekday
    val dateFormat = remember {
        SimpleDateFormat("d MMMM", Locale.getDefault())
    }

    val dayDates = days.mapIndexed { index, day ->

        val calendar = weekStart.clone() as Calendar

        calendar.add(Calendar.DAY_OF_MONTH, index)

        day to dateFormat.format(calendar.time)
    }

    // Calculate completed tasks and progress
    val completedCount = tasks.count { task ->
        completionTask.contains(task.id)
    }

    val progress = if (tasks.isEmpty()) {
        0f
    } else {
        completedCount.toFloat() / tasks.size
    }
    // Animate weekly progress
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(durationMillis = 600),
        label = "WeeklyProgress"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp, vertical = 20.dp)
    ) {

        Text(
            text = "My Cleaning Tasks",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Organise your weekly cleaning.",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(20.dp))

        //progress summary
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {

            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Text(
                        text = "Weekly Progress",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )

                    Text(
                        text = "${(animatedProgress * 100).toInt()}%",                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Green
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                LinearProgressIndicator(
                    progress = { animatedProgress  },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp),
                    color = Green,
                    trackColor = MaterialTheme.colorScheme.surface
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "$completedCount of ${tasks.size} tasks completed",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        //tasks grouped by day
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            dayDates.forEach { (day, date) ->

                val dailyTasks = tasks.filter {
                    it.day == day
                }


                if (dailyTasks.isNotEmpty()) {

                    //Day heading
                    item {

                        Column {

                            Text(
                                text = day,
                                fontSize = 21.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground
                            )

                            Text(
                                text = date,
                                fontSize = 19.sp,
                                color = Green
                            )
                        }
                    }

                    //tasks for that day
                    items(
                        items = dailyTasks,
                        key = { it.id }
                    ) { task ->

                        val isCompleted =
                            completionTask.contains(task.id)

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            )
                        ) {

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Checkbox(
                                    checked = isCompleted,
                                    onCheckedChange = { checked ->
                                        onTaskCompleted(task.id, checked)
                                    },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = Green
                                    )
                                )

                                Spacer(
                                    modifier = Modifier.width(10.dp)
                                )

                                //Task info
                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {

                                    Text(
                                        text = task.title,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (isCompleted) {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        } else {
                                            MaterialTheme.colorScheme.onSurface
                                        }
                                    )

                                    Spacer(
                                        modifier = Modifier.height(5.dp)
                                    )
                                    Text(
                                        text = "${task.room} • ${task.priority}",
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = when (task.priority) {
                                            "High" -> Color(0xFFD32F2F)
                                            "Medium" -> Color(0xFFE69500)
                                            "Low" -> Color(0xFF388E3C)
                                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                                        }
                                    )
                                }

                                //Animated completed status
                                AnimatedVisibility(
                                    visible = isCompleted,
                                    enter = fadeIn(
                                        animationSpec = tween(300)
                                    ),
                                    exit = fadeOut(
                                        animationSpec = tween(300)
                                    )
                                ) {

                                    Text(
                                        text = "Done",
                                        fontSize = 14.sp,
                                        color = Green,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                        IconButton(
                            onClick = {
                                taskToDelete = task
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete ${task.title}",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
            item(key = "cleaning_tip") {
                CleaningTipCard()
            }
        }
        // Delete confirmation dialog
        taskToDelete?.let { task ->

            AlertDialog(
                onDismissRequest = {
                    taskToDelete = null
                },

                title = {
                    Text("Delete Task?")
                },

                text = {
                    Text(
                        "Are you sure you want to delete '${task.title}'?"
                    )
                },

                confirmButton = {

                    TextButton(
                        onClick = {
                            onDeleteTask(task.id)
                            taskToDelete = null
                        }
                    ) {

                        Text(
                            text = "Delete",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                },

                dismissButton = {

                    TextButton(
                        onClick = {
                            taskToDelete = null
                        }
                    ) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
    }