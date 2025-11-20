package com.example.habittrackerapp.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittrackerapp.data.repository.HabitsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.Date

class HabitDetailViewModel(private val habitRepository: HabitsRepository) : ViewModel() {

    var _habitUiState = MutableStateFlow(HabitUiState())
    val habitUiState: StateFlow<HabitUiState> = _habitUiState

    private val _habitStats = MutableStateFlow(HabitStats())
    val habitStats: StateFlow<HabitStats> = _habitStats

    fun getHabit(habitId: Int) {
        viewModelScope.launch {
            habitRepository.getHabitById(habitId).collect { habit ->
                habit?.let {
                    _habitUiState.value = it.toHabitUiState()
                    calculateHabitStats(it)
                }
            }
        }
    }

    private fun calculateHabitStats(habit: com.example.habittrackerapp.data.model.Habit) {

        val daysSinceCreated = calculateDaysBetween(habit.created, Date())
        val completionRate = if (habit.isCompleted) 100 else 0 // Simplified

        _habitStats.value = HabitStats(
            totalDays = daysSinceCreated,
            completedDays = if (habit.isCompleted) 1 else 0,
            currentStreak = if (habit.isCompleted) 1 else 0,
            bestStreak = if (habit.isCompleted) 1 else 0,
            completionRate = completionRate
        )
    }

    private fun calculateDaysBetween(startDate: Date, endDate: Date): Int {
        val calendar1 = Calendar.getInstance()
        val calendar2 = Calendar.getInstance()
        calendar1.time = startDate
        calendar2.time = endDate

        val diffInMillis = calendar2.timeInMillis - calendar1.timeInMillis
        return (diffInMillis / (1000 * 60 * 60 * 24)).toInt()
    }
}

data class HabitStats(
    val totalDays: Int = 0,
    val completedDays: Int = 0,
    val currentStreak: Int = 0,
    val bestStreak: Int = 0,
    val completionRate: Int = 0
)