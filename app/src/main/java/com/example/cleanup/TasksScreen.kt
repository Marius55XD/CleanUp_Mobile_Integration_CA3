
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

//cleaning task data
data class ScheduledCleaningTask(
    val id: Int,
    val title: String,
    val room: String,
    val day: String,
    val time: String
)

private val Green = Color(0xFF559B83)
private val LightBackground = Color(0xFFF5F7F4)
private val DarkText = Color(0xFF293B34)

@Composable
fun TasksScreen() {

    //Sample cleaning tasks
    val tasks = remember {
        listOf(
            ScheduledCleaningTask(
                1, "Clean kitchen counters", "Kitchen", "Monday", "10:00 AM"
            ),
            ScheduledCleaningTask(
                2, "Vacuum living room", "Living Room", "Monday", "12:00 PM"
            ),
            ScheduledCleaningTask(
                3, "Clean bathroom", "Bathroom", "Tuesday", "9:00 AM"
            ),
            ScheduledCleaningTask(
                4, "Wash clothes", "Laundry", "Tuesday", "2:00 PM"
            ),
            ScheduledCleaningTask(
                5, "Change bedsheets", "Bedroom", "Wednesday", "10:00 AM"
            ),
            ScheduledCleaningTask(
                6, "Dust furniture", "Living Room", "Wednesday", "11:00 AM"
            ),
            ScheduledCleaningTask(
                7, "Mop floors", "Kitchen", "Thursday", "10:00 AM"
            ),
            ScheduledCleaningTask(
                8, "Clean windows", "Living Room", "Friday", "11:00 AM"
            ),
            ScheduledCleaningTask(
                9, "Take out rubbish", "Kitchen", "Saturday", "9:00 AM"
            ),
            ScheduledCleaningTask(
                10, "Clean and organise hallway", "Hallway", "Sunday", "11:00 AM"
            )

        )
    }

    //Store completed task IDs
    val completedTasks = remember {
        mutableStateListOf<Int>()
    }

    val days = listOf(
        "Monday",
        "Tuesday",
        "Wednesday",
        "Thursday",
        "Friday",
        "Saturday",
        "Sunday"
    )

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
    val dateFormat = SimpleDateFormat("d MMMM", Locale.getDefault())

    val dayDates = days.mapIndexed { index, day ->
        val calendar = weekStart.clone() as Calendar
        calendar.add(Calendar.DAY_OF_MONTH, index)

        day to dateFormat.format(calendar.time)
    }

    val completedCount = completedTasks.size
    val progress = completedCount.toFloat() / tasks.size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LightBackground)
            .padding(horizontal = 16.dp, vertical = 20.dp)
    ) {

        Text(
            text = "My Cleaning Tasks",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = DarkText
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Organise your weekly cleaning.",
            fontSize = 16.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(20.dp))

        //Progress summary
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFDCEDE5)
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
                        color = DarkText
                    )

                    Text(
                        text = "${(progress * 100).toInt()}%",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Green
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp),
                    color = Green,
                    trackColor = Color.White
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "$completedCount of ${tasks.size} tasks completed",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        //Tasks grouped by day
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            dayDates.forEach { (day, date) ->

                val dailyTasks = tasks.filter {
                    it.day == day
                }

                if (dailyTasks.isNotEmpty()) {

                    item {
                        Column {

                            Text(
                                text = day,
                                fontSize = 21.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkText
                            )

                            Text(
                                text = date,
                                fontSize = 19.sp,
                                color = Green
                            )
                        }
                    }

                    items(
                        dailyTasks,
                        key = { it.id }
                    ) { task ->

                        val isCompleted =
                            completedTasks.contains(task.id)

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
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

                                        if (checked) {
                                            completedTasks.add(task.id)
                                        } else {
                                            completedTasks.remove(task.id)
                                        }
                                    },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = Green
                                    )
                                )

                                Spacer(
                                    modifier = Modifier.width(10.dp)
                                )

                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {

                                    Text(
                                        text = task.title,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (isCompleted)
                                            Color.Gray
                                        else
                                            DarkText
                                    )

                                    Spacer(
                                        modifier = Modifier.height(5.dp)
                                    )
                                    Text(
                                        text = "${task.room} • ${task.time}",
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = Color(0xFF68756F)
                                    )
                                }

                                if (isCompleted) {
                                    Text(
                                        text = "Done",
                                        fontSize = 14.sp,
                                        color = Green,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
