package com.example.cleanup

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.YearMonth
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.ui.Alignment
import androidx.compose.ui.focus.focusModifier
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.widthIn

private val PrimaryGreen = Color(0xFF559B83)

// Cleaning task data
data class CleaningTask(
    val title: String,
    val room: String,
    val time: String,
    val description: String = "",
    val scheduledDate: String = "",
    val priority: String = "Medium"
)

@Composable
fun HomeScreen(
    tasks: List<ScheduledCleaningTask>,
    completedTasks: Set<Int>,
    onTaskCompleted: (Int, Boolean) -> Unit
) {

    // Calendar state
    var currentMonth by remember {
        mutableStateOf(YearMonth.now())
    }

    var selectedDate by remember {
        mutableIntStateOf(LocalDate.now().dayOfMonth)
    }

    //currently selected on the calendar
    val selectedDateKey = currentMonth
        .atDay(selectedDate)
        .toString()

 //scheduled for the selected date
    val dailyTasks = tasks.filter { task ->
        task.scheduledDate == selectedDateKey
    }

//progress for the selected date
    val completedCount = dailyTasks.count { task ->
        completedTasks.contains(task.id)
    }

    val progress = if (dailyTasks.isEmpty()) {
        0f
    } else {
        completedCount.toFloat() / dailyTasks.size
    }
    // Animate cleaning progress
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(durationMillis = 600),
        label = "CleaningProgress"
    )

    val calendarDays =
        List(currentMonth.atDay(1).dayOfWeek.value - 1) { 0 } +
                (1..currentMonth.lengthOfMonth()).toList()

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {

        //Check available screen width
        val isTablet = maxWidth >= 600.dp

        //Responsive values
        val horizontalPadding = if(isTablet) 32.dp else 16.dp
        val headingSize = if(isTablet) 36.sp else 30.sp
        val sectionHeadingSize = if(isTablet) 24.sp else 20.sp
        val calenderHeight = if(isTablet) 240.dp else 180.dp


        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
                    .weight(1f)
                    .padding(vertical = 16.dp)
            ){

            // App heading
            Text(
                text = "CleanUp.",
                fontSize = headingSize,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = "Your home, your schedule.",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Calendar card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 650.dp)
                    .align(Alignment.CenterHorizontally),
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    //Month and year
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
                            color = MaterialTheme.colorScheme.onSurface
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

                    // Weekday names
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
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontSize = 13.sp
                                    )
                                }
                            }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Calendar dates
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(7),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(calenderHeight),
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
                                        if (day == selectedDate && day != 0) {
                                            PrimaryGreen
                                        } else {
                                            MaterialTheme.colorScheme.surfaceVariant
                                        }
                                    )
                                    .clickable(enabled = day != 0) {
                                        selectedDate = day
                                    },
                                contentAlignment = Alignment.Center
                            ) {

                                if (day != 0) {

                                    Text(
                                        text = day.toString(),
                                        color = if (day == selectedDate) {
                                            Color.White
                                        } else {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        },
                                        fontWeight = if (day == selectedDate) {
                                            FontWeight.Bold
                                        } else {
                                            FontWeight.Normal
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Cleaning tasks heading
            Text(
                text = "Cleaning Tasks",
                fontSize = sectionHeadingSize,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = "Tasks for ${
                    currentMonth.month.getDisplayName(
                        TextStyle.FULL,
                        Locale.ENGLISH
                    )
                } $selectedDate",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Scrollable tasks list
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                itemsIndexed(dailyTasks) { _, task ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )
                    ) {

                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Checkbox(
                                checked = completedTasks.contains(task.id),
                                onCheckedChange = { checked ->
                                    onTaskCompleted(task.id, checked)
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
                                    color = MaterialTheme.colorScheme.onSurface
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
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Cleaning progress
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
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
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )

                        Text(
                            text = "${(animatedProgress * 100).toInt()}%",
                            fontWeight = FontWeight.Bold,
                            color = PrimaryGreen
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    LinearProgressIndicator(
                        progress = { animatedProgress  },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(CircleShape),
                        color = PrimaryGreen,
                        trackColor = MaterialTheme.colorScheme.surface
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "$completedCount of ${dailyTasks.size} tasks completed",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }

        }
    }
  }
}
