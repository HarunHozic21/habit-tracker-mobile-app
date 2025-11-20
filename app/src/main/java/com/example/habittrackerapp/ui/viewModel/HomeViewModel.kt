package com.example.habittrackerapp.ui.viewModel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittrackerapp.data.model.Habit // Ensure this is your correct Habit model path
import com.example.habittrackerapp.data.repository.HabitsRepository
import com.example.habittrackerapp.data.service.AchievementService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class HomeViewModel(
    private val habitRepository: HabitsRepository,
    private val achievementService: AchievementService,
    savedStateHandle: SavedStateHandle
): ViewModel() {

    private val _habitsScreenUiState = MutableStateFlow<HabitsUiState>(HabitsUiState(emptyList()))

    val habitScreenUiState: StateFlow<HabitsUiState> = _habitsScreenUiState.asStateFlow()

    init {
        viewModelScope.launch {
            habitRepository.getAllHabits().collect { habitsList ->
                _habitsScreenUiState.value = HabitsUiState(habits = habitsList)
            }
        }
    }

    fun toggleHabitCompletion(habitId: Int, isCompleted: Boolean) {
        viewModelScope.launch {
            try {
                val currentHabit = habitRepository.getHabitById(habitId).first()
                currentHabit?.let { habit ->
                    val updatedHabit = habit.copy(isCompleted = isCompleted)
                    habitRepository.update(updatedHabit)

                    if (isCompleted) {
                        val newAchievements = achievementService.checkAndUpdateAchievements()
                        if (newAchievements.isNotEmpty()) {
                            println("🎉 New achievement unlocked: ${newAchievements.first().name}!")
                        }
                    }
                }
            } catch (e: Exception) {
                println("Error toggling habit completion: ${e.message}")
            }
        }
    }


    fun completeHabit(habitId: Int) {
        toggleHabitCompletion(habitId, true)
    }

    fun uncompleteHabit(habitId: Int) {
        toggleHabitCompletion(habitId, false)
    }
}

data class HabitsUiState(val habits: List<Habit>)

