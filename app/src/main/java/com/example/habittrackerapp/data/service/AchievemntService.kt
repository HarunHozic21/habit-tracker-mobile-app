package com.example.habittrackerapp.data.service

import com.example.habittrackerapp.data.model.Achievement
import com.example.habittrackerapp.data.model.PredefinedAchievements
import com.example.habittrackerapp.data.model.UserAchievement
import com.example.habittrackerapp.data.repository.HabitsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import java.util.Date
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AchievementService @Inject constructor(
    private val habitsRepository: HabitsRepository
) {

    suspend fun checkAndUpdateAchievements(): List<Achievement> {
        val newlyUnlocked = mutableListOf<Achievement>()
        val allHabits = habitsRepository.getAllHabits().first()

        val completedHabitsCount = allHabits.count { it.isCompleted }

        val currentStreak = calculateCurrentStreak(allHabits)

        PredefinedAchievements.ALL_ACHIEVEMENTS.forEach { achievement ->
            val isUnlocked = when (achievement.achievementId) {
                1 -> completedHabitsCount >= 1
                2 -> completedHabitsCount >= 5
                3 -> completedHabitsCount >= 10
                4 -> currentStreak >= 7
                5 -> currentStreak >= 30
                else -> false
            }

            if (isUnlocked && !isAchievementUnlocked(achievement.achievementId)) {
                newlyUnlocked.add(achievement)
            }
        }

        return newlyUnlocked
    }

    fun getAllUserAchievements(): Flow<List<UserAchievement>> = flow {
        val allHabits = habitsRepository.getAllHabits().first()
        val completedHabitsCount = allHabits.count { it.isCompleted }
        val currentStreak = calculateCurrentStreak(allHabits)

        val userAchievements = PredefinedAchievements.ALL_ACHIEVEMENTS.map { achievement ->
            val (progress, target, isUnlocked) = when (achievement.achievementId) {
                1 -> Triple(completedHabitsCount.coerceAtMost(1), 1, completedHabitsCount >= 1)
                2 -> Triple(completedHabitsCount.coerceAtMost(5), 5, completedHabitsCount >= 5)
                3 -> Triple(completedHabitsCount.coerceAtMost(10), 10, completedHabitsCount >= 10)
                4 -> Triple(currentStreak.coerceAtMost(7), 7, currentStreak >= 7)
                5 -> Triple(currentStreak.coerceAtMost(30), 30, currentStreak >= 30)
                else -> Triple(0, 1, false)
            }

            UserAchievement(
                achievement = achievement,
                isUnlocked = isUnlocked,
                unlockedDate = if (isUnlocked) Date() else null,
                progress = progress,
                target = target
            )
        }

        emit(userAchievements)
    }

    private fun calculateCurrentStreak(habits: List<com.example.habittrackerapp.data.model.Habit>): Int {
        return habits.count { it.isCompleted }
    }

    private suspend fun isAchievementUnlocked(achievementId: Int): Boolean {
        return false
    }
}