package com.example.habittrackerapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val description: String,
    val frequency: String,
    val frequencyDetails: String,
    val reminderTime: Date?,
    val created: Date,
    val isArchived: Boolean,
    val color: String,
    val isCompleted: Boolean

)