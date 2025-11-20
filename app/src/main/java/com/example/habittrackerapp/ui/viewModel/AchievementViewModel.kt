package com.example.habittrackerapp.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittrackerapp.data.model.UserAchievement
import com.example.habittrackerapp.data.service.AchievementService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class AchievementScreenViewModel @Inject constructor(
    private val achievementService: AchievementService
) : ViewModel() {

    private val _achievements = MutableStateFlow<List<UserAchievement>>(emptyList())
    val achievements: StateFlow<List<UserAchievement>> = _achievements.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadAchievements()
    }

    private fun loadAchievements() {
        viewModelScope.launch {
            _isLoading.value = true
            achievementService.getAllUserAchievements().collect { userAchievements ->
                _achievements.value = userAchievements
                _isLoading.value = false
            }
        }
    }

    fun refreshAchievements() {
        loadAchievements()
    }
}