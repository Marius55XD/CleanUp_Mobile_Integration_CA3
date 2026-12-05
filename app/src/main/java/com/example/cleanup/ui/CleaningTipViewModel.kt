package com.example.cleanup.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cleanup.CleaningApi
import com.example.cleanup.CleaningTip
import kotlinx.coroutines.launch
import java.io.IOException
import retrofit2.HttpException

sealed interface CleaningTipUiState {
    data class Success(
        val tips: List<CleaningTip>
    ) : CleaningTipUiState

    object Error : CleaningTipUiState
    object Loading : CleaningTipUiState
}

class CleaningTipViewModel : ViewModel() {

    var cleaningTipUiState: CleaningTipUiState
            by mutableStateOf(CleaningTipUiState.Loading)
        private set

    init {
        getCleaningTips()
    }

    fun getCleaningTips() {
        viewModelScope.launch {

            cleaningTipUiState = CleaningTipUiState.Loading

            cleaningTipUiState = try {
                val tips = CleaningApi.retrofitService.getTips()
                CleaningTipUiState.Success(tips)

            } catch (e: IOException) {
                CleaningTipUiState.Error

            } catch (e: HttpException) {
                CleaningTipUiState.Error
            }
        }
    }
}