
package com.example.cleanup

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

private val NavigationGreen = androidx.compose.ui.graphics.Color(0xFF559B83)

data class NavigationItem(
    val title: String,
    val icon: ImageVector,
    val route: String
)

@Composable
fun BottomNavigationBar(
    currentRoute: String?,
    onItemSelected: (String) -> Unit
) {

    val items = listOf(

        NavigationItem(
            title = "Home",
            icon = Icons.Default.CalendarMonth,
            route = "home"
        ),

        NavigationItem(
            title = "Tasks",
            icon = Icons.Default.Checklist,
            route = "tasks"
        ),

        NavigationItem(
            title = "Add Task",
            icon = Icons.Default.Add,
            route = "add_task"
        ),

        NavigationItem(
            title = "Settings",
            icon = Icons.Default.Settings,
            route = "settings"
        )
    )

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface
    ) {

        items.forEach { item ->

            NavigationBarItem(
                selected = currentRoute == item.route,

                onClick = {
                    onItemSelected(item.route)
                },

                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title
                    )
                },

                label = {
                    Text(item.title)
                },

                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = NavigationGreen,
                    selectedTextColor = NavigationGreen,
                    indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}
