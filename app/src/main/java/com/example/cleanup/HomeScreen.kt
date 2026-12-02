
package com.example.cleanup


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.YearMonth
import java.time.format.TextStyle
import java.util.Locale
import java.time.LocalDate


private val BackgroundColour = Color(0xFFF5F7F4)
private val PrimaryGreen = Color(0xFF559B83)
private val LightGreen = Color(0xFFDCEDE5)
private val DarkText = Color(0xFF293B34)

//cleaning task data
data class CleaningTask(
    val title: String,
    val room: String,
    val time: String,
    val description: String = "",
    val scheduledDate: String = "",
    val priority: String = "Medium"
)

@Composable
fun HomeScreen() {

    //Calendar state
    var currentMonth by remember {
        mutableStateOf(YearMonth.now())
    }

    var selectedDate by remember {
        mutableIntStateOf(LocalDate.now().dayOfMonth)
    }

    var showAddTask by remember {
        mutableStateOf(false)
    }

    //cleaning tasks
    val tasks = remember {
        mutableStateListOf(
            CleaningTask("Clean kitchen counters", "Kitchen", "10:00 AM"),
            CleaningTask("Vacuum the floor", "Living Room", "12:00 PM"),
            CleaningTask("Clean bathroom", "Bathroom", "3:00 PM")
        )
    }

    //completion status
    val completedTasks = remember {
        mutableStateListOf(false, true, false)
    }

    val completedCount = completedTasks.count { it }
    val progress = completedCount.toFloat() / tasks.size

    val calendarDays =
        List(currentMonth.atDay(1).dayOfWeek.value - 1) { 0 } +
                (1..currentMonth.lengthOfMonth()).toList()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColour)
            .padding(16.dp)
    ) {
        if (showAddTask) {

            AddTaskScreen(
                onBack = {
                    showAddTask = false
                },
                onSave = { title, description, room, date, priority ->

                    tasks.add(
                        CleaningTask(
                            title = title,
                            room = room,
                            time = if (date.isBlank()) "No date" else date,
                            description = description,
                            scheduledDate = date,
                            priority = priority
                        )
                    )

                    completedTasks.add(false)

                    showAddTask = false
                }
            )

        } else {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(BackgroundColour)
                    .padding(16.dp)
            ) {

                Text(
                    text = "CleanUp.",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )


                Text(
                    text = "Your home, your schedule.",
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(24.dp))

                //calendar card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        //month and year
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = currentMonth.month.getDisplayName(
                                    TextStyle.FULL,
                                    Locale.ENGLISH
                                ) + " ${currentMonth.year}",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkText
                            )

                            Row {
                                TextButton(
                                    onClick = {
                                        currentMonth = currentMonth.minusMonths(1)
                                        selectedDate = 1
                                    }
                                ) {
                                    Text("<", color = PrimaryGreen)
                                }

                                TextButton(
                                    onClick = {
                                        currentMonth = currentMonth.plusMonths(1)
                                        selectedDate = 1
                                    }
                                ) {
                                    Text(">", color = PrimaryGreen)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        //week names
                        Row(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            listOf("M", "T", "W", "T", "F", "S", "S")
                                .forEach { day ->

                                    Box(
                                        modifier = Modifier.weight(1f),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = day,
                                            color = Color.Gray,
                                            fontSize = 13.sp
                                        )
                                    }
                                }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        //Calendar dates
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(9),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp),
                            userScrollEnabled = false
                        ) {

                            items(calendarDays.size) { index ->

                                val day = calendarDays[index]

                                Box(
                                    modifier = Modifier
                                        .aspectRatio(1f)
                                        .padding(3.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (day == selectedDate && day != 0)
                                                PrimaryGreen
                                            else
                                                LightGreen
                                        )
                                        .clickable(enabled = day != 0) {
                                            selectedDate = day
                                        },
                                    contentAlignment = Alignment.Center
                                ) {

                                    if (day != 0) {
                                        Text(
                                            text = day.toString(),
                                            color = if (day == selectedDate)
                                                Color.White
                                            else
                                                DarkText,
                                            fontWeight = if (day == selectedDate)
                                                FontWeight.Bold
                                            else
                                                FontWeight.Normal
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Cleaning Tasks",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                Text(
                    text = "Tasks for ${
                        currentMonth.month.getDisplayName(
                            TextStyle.FULL,
                            Locale.ENGLISH
                        )
                    } $selectedDate",
                    fontSize = 13.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(12.dp))

                //scrollable tasks list
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    itemsIndexed(tasks) { index, task ->

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            )
                        ) {

                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Checkbox(
                                    checked = completedTasks[index],
                                    onCheckedChange = {
                                        completedTasks[index] = it
                                    },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = PrimaryGreen
                                    )
                                )

                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {

                                    Text(
                                        text = task.title,
                                        fontWeight = FontWeight.SemiBold,
                                        color = DarkText
                                    )

                                    Text(
                                        text = "${task.room} • ${task.time}",
                                        fontSize = 12.sp,
                                        color = Color.Gray
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                //progress
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = LightGreen
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {

                            Text(
                                text = "Cleaning Progress",
                                fontWeight = FontWeight.Bold,
                                color = DarkText
                            )

                            Text(
                                text = "${(progress * 100).toInt()}%",
                                fontWeight = FontWeight.Bold,
                                color = PrimaryGreen
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(CircleShape),
                            color = PrimaryGreen,
                            trackColor = Color.White
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "$completedCount of ${tasks.size} tasks completed",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Bottom Navigation Bar
                NavigationBar(
                    modifier = Modifier.offset(y = 23.dp),
                    containerColor = BackgroundColour,
                    tonalElevation = 0.dp
                ) {

                    NavigationBarItem(
                        selected = true,
                        onClick = {},
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = "Home"
                            )
                        },
                        label = { Text("Home") }
                    )

                    NavigationBarItem(
                        selected = false,
                        onClick = {
                            // Tasks screen will be added later
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Checklist,
                                contentDescription = "Tasks"
                            )
                        },
                        label = { Text("Tasks") }
                    )

                    NavigationBarItem(
                        selected = false,
                        onClick = {
                            showAddTask = true
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.AddCircle,
                                contentDescription = "Add Task"
                            )
                        },
                        label = { Text("Add Task") }
                    )

                    NavigationBarItem(
                        selected = false,
                        onClick = {
                            // Progress screen will be added later
                        },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.BarChart,
                                contentDescription = "Progress"
                            )
                        },
                        label = { Text("Progress") }
                    )
                }
            }
        }
    }
}