
package com.example.cleanup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileScreen(
    darkModeEnabled: Boolean,
    onDarkModeChange: (Boolean) -> Unit
) {

    var name by remember { mutableStateOf("John Smith") }
    var email by remember { mutableStateOf("john.smith@email.com") }

    var notificationsEnabled by remember { mutableStateOf(true) }

    var showEditDialog by remember { mutableStateOf(false) }
    var showPreferencesDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        // Page heading
        Text(
            text = "Settings",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        // Profile header
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {

            Row(
                modifier = Modifier.padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(65.dp)
                        .background(
                            MaterialTheme.colorScheme.primary,
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = name.split(" ")
                            .mapNotNull { it.firstOrNull() }
                            .take(2)
                            .joinToString(""),
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.width(15.dp))

                Column(modifier = Modifier.weight(1f)) {

                    Text(
                        text = name,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = email,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                TextButton(
                    onClick = { showEditDialog = true }
                ) {
                    Text("Edit")
                }
            }
        }

        // Account section
        ProfileSectionTitle("My Account")

        ProfileOption(
            title = "Personal Information",
            subtitle = "Update your name and email",
            onClick = { showEditDialog = true }
        )

        ProfileOption(
            title = "Cleaning Preferences",
            subtitle = "Manage your cleaning preferences",
            onClick = { showPreferencesDialog = true }
        )

        // Settings section
        ProfileSectionTitle("Settings")

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp)
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                // Notifications setting
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {

                        Text(
                            text = "Notifications",
                            fontWeight = FontWeight.SemiBold
                        )

                        Text(
                            text = "Receive cleaning reminders",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Switch(
                        checked = notificationsEnabled,
                        onCheckedChange = {
                            notificationsEnabled = it
                        }
                    )
                }

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp)
                )

                // Dark mode setting
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {

                        Text(
                            text = "Dark Mode",
                            fontWeight = FontWeight.SemiBold
                        )

                        Text(
                            text = "Change the app appearance",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Switch(
                        checked = darkModeEnabled,
                        onCheckedChange = onDarkModeChange
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))
    }

    // Edit profile dialog
    if (showEditDialog) {

        AlertDialog(
            onDismissRequest = {
                showEditDialog = false
            },
            title = {
                Text("Edit Profile")
            },
            text = {

                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Full Name") },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email Address") },
                        singleLine = true
                    )
                }
            },
            confirmButton = {

                TextButton(
                    onClick = { showEditDialog = false }
                ) {
                    Text("Save")
                }
            },
            dismissButton = {

                TextButton(
                    onClick = { showEditDialog = false }
                ) {
                    Text("Cancel")
                }
            }
        )
    }

    // Cleaning preferences dialog
    if (showPreferencesDialog) {

        AlertDialog(
            onDismissRequest = {
                showPreferencesDialog = false
            },
            title = {
                Text("Cleaning Preferences")
            },
            text = {

                Text(
                    "You can use this section to manage preferred " +
                            "cleaning days, rooms and reminder times."
                )
            },
            confirmButton = {

                TextButton(
                    onClick = { showPreferencesDialog = false }
                ) {
                    Text("Close")
                }
            }
        )
    }
}

@Composable
fun ProfileSectionTitle(title: String) {

    Text(
        text = title,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun ProfileOption(
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        onClick = onClick
    ) {

        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = title,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = "›",
                fontSize = 25.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
