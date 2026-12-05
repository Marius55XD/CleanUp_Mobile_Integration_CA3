package com.example.cleanup

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cleanup.ui.CleaningTipUiState
import com.example.cleanup.ui.CleaningTipViewModel
import androidx.compose.runtime.remember

@Composable
fun CleaningTipCard(
    tipViewModel: CleaningTipViewModel = viewModel()
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Cleaning Tip",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            when (val state = tipViewModel.cleaningTipUiState) {

                is CleaningTipUiState.Loading -> {
                    CircularProgressIndicator()
                }

                is CleaningTipUiState.Success -> {
                    val randomTip = remember(state.tips) {
                        state.tips.randomOrNull()?.tip
                            ?: "No cleaning tips available."
                    }

                    Text(text = randomTip)
                }

                is CleaningTipUiState.Error -> {
                    Text("Unable to load cleaning tips.")

                    TextButton(
                        onClick = {
                            tipViewModel.getCleaningTips()
                        }
                    ) {
                        Text("Try Again")
                    }
                }
            }
        }
    }
}