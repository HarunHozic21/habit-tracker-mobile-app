package com.example.habittrackerapp.ui.viewModel


import com.example.habittrackerapp.data.model.Habit
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class HabitDetails(
    var id: Int = 0,
    var name: String = "",
    var description: String = "",
    var frequency: String = "Daily",
    var frequencyDetails: String = "Every day",
    var color: String = "Blue"
)

data class HabitUiState(
    val habitDetails: HabitDetails = HabitDetails(),
    val isEntryValid: Boolean = false
)

fun HabitDetails.toHabit(): Habit {
    val dateFormatter = SimpleDateFormat("hh:mm a", Locale.getDefault())
    val reminderDate: Date? = dateFormatter.parse("08:00 AM")
    val createdDate = dateFormatter.parse("08:00 AM")

    return Habit(
        id = id,
        name = name,
        description = description,
        frequency = frequency,
        frequencyDetails = frequencyDetails,
        reminderTime = reminderDate,
        created = createdDate,
        color = color,
        isCompleted = false,
        isArchived = false
    )
}

fun Habit.tohabitDetails() = HabitDetails(
    id = id,
    name = name,
    description = description,
    frequency = frequency,
    frequencyDetails = frequencyDetails,
    color = color
)

fun Habit.toHabitUiState(isEntryValid: Boolean = false): HabitUiState = HabitUiState(
    habitDetails = this.tohabitDetails(),
    isEntryValid = isEntryValid
)