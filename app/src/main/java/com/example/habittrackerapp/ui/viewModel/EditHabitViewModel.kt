package com.example.habittrackerapp.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittrackerapp.data.repository.HabitsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class EditHabitViewModel(private val habitRepository: HabitsRepository) : ViewModel() {

    var _habitUiState = MutableStateFlow(HabitUiState())
    val habitUiState: StateFlow<HabitUiState> = _habitUiState

    fun getHabit(habitId: Int) {
        viewModelScope.launch {
            habitRepository.getHabitById(habitId).collect { habit ->
                habit?.let {
                    _habitUiState.value = it.toHabitUiState()
                }
            }
        }
    }

    fun updateHabit() {
        viewModelScope.launch {
            val habitDetails = habitUiState.value.habitDetails;
            println("habitDetails ========= $habitDetails")
            habitRepository.update(habitDetails.toHabit())
        }
    }

    fun deleteHabit() {
        viewModelScope.launch {
            val habitDetails = habitUiState.value.habitDetails;
            println("habitDetails DELETE ========= $habitDetails")
            habitRepository.delete(habitDetails.toHabit())
        }
    }


}