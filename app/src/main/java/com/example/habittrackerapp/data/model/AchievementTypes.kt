package com.example.habittrackerapp.data.model

data class UserAchievement(
    val achievement: Achievement,
    val isUnlocked: Boolean,
    val unlockedDate: java.util.Date?,
    val progress: Int,
    val target: Int
) {
    val progressPercentage: Int
        get() = if (target > 0) (progress * 100 / target).coerceAtMost(100) else 0
}

object PredefinedAchievements {
    val FIRST_HABIT = Achievement(
        achievementId = 1,
        name = "First Steps",
        description = "Complete your first habit",
        criteriaDetails = "Complete 1 habit",
        iconUrl = "🎯"
    )

    val FIVE_HABITS = Achievement(
        achievementId = 2,
        name = "Getting Started",
        description = "Complete 5 habits",
        criteriaDetails = "Complete 5 habits",
        iconUrl = "🌟"
    )

    val TEN_HABITS = Achievement(
        achievementId = 3,
        name = "Habit Builder",
        description = "Complete 10 habits",
        criteriaDetails = "Complete 10 habits",
        iconUrl = "🏆"
    )

    val WEEK_STREAK = Achievement(
        achievementId = 4,
        name = "Week Warrior",
        description = "Maintain a 7-day streak",
        criteriaDetails = "Complete habits for 7 consecutive days",
        iconUrl = "🔥"
    )

    val MONTH_STREAK = Achievement(
        achievementId = 5,
        name = "Monthly Master",
        description = "Maintain a 30-day streak",
        criteriaDetails = "Complete habits for 30 consecutive days",
        iconUrl = "💎"
    )

    val ALL_ACHIEVEMENTS = listOf(
        FIRST_HABIT,
        FIVE_HABITS,
        TEN_HABITS,
        WEEK_STREAK,
        MONTH_STREAK
    )
}