package com.example.habittrackerapp.ui.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.habittrackerapp.data.repository.HabitsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AddHabitViewModel(private val habitRepository: HabitsRepository): ViewModel() {

    var habitUiState by mutableStateOf(HabitUiState())
        private set

    suspend fun save(): Boolean {
        return withContext(Dispatchers.IO) {
            habitRepository.insert(habitUiState.habitDetails.toHabit())
            true
        }
    }

    fun updateUiState(bookDetails: HabitDetails) {
        habitUiState =
            HabitUiState(habitDetails = bookDetails, isEntryValid = false)
    }

}

