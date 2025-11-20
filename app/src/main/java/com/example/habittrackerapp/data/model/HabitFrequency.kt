package com.example.habittrackerapp.data.model

enum class HabitFrequency(val displayName: String, val description: String) {
    DAILY("Daily", "Every day"),
    WEEKLY("Weekly", "Once per week"),
    WEEKDAYS("Weekdays", "Monday to Friday"),
    WEEKENDS("Weekends", "Saturday and Sunday"),
    CUSTOM("Custom", "Custom schedule")
}
