package com.example.habittrackerapp.ui.viewModel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.habittrackerapp.HabbitTrackerApplication
import com.example.habittrackerapp.data.service.AchievementService


object AppViewModelProvider {

    val Factory = viewModelFactory {

        initializer {
            HomeViewModel(
                habitRepository = habitApp().container.habitsRepository,
                achievementService = AchievementService(habitApp().container.habitsRepository), // Add this line
                savedStateHandle = this.createSavedStateHandle(),
            )
        }
        initializer {
            AddHabitViewModel(
                habitApp().container.habitsRepository
            )
        }

        initializer {
            HabitDetailViewModel(
                habitApp().container.habitsRepository
            )
        }

        initializer {
            EditHabitViewModel(
                habitApp().container.habitsRepository
            )
        }

    }
}

fun CreationExtras.habitApp(): HabbitTrackerApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as HabbitTrackerApplication)