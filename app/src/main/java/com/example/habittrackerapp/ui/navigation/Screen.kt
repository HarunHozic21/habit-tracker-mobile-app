// In a new file, e.g., navigation/Screen.kt
package com.example.habittrackerapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.EmojiEvents // Or CheckCircle, Star etc.
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Home", Icons.Filled.Home)
    object Achievements : Screen("achievements", "Achievements", Icons.Filled.EmojiEvents)
    object Settings : Screen("settings", "Settings", Icons.Filled.Settings)
    object Login : Screen("login", "Login", Icons.Filled.Home)
    object AddHabit : Screen("add_habit", "Add Habit", Icons.Filled.Home)
    object HabitDetail : Screen("habit_detail/{habitId}", "Habit Details", Icons.Filled.Home)
    object EditHabit : Screen("edit_habit/{habitId}", "Edit Habit", Icons.Filled.Home)

    companion object {
        fun fromRoute(route: String?): Screen? {
            return when (route?.split("/")?.firstOrNull()) {
                Home.route -> Home
                Achievements.route -> Achievements
                Settings.route -> Settings
                Login.route -> Login
                AddHabit.route -> AddHabit
                "habit_detail" -> HabitDetail
                "edit_habit" -> EditHabit
                else -> null
            }
        }
    }
}