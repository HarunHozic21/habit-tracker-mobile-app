// In: data/model/Streak.kt
package com.example.habittrackerapp.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "streaks",
    foreignKeys = [
        ForeignKey(
            entity = Habit::class,
            parentColumns = ["id"],
            childColumns = ["habitId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = User::class, // Assuming you have a User entity
            parentColumns = ["userId"], // Assuming User entity has 'id' as PrimaryKey
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    // Ensures one streak record per user per habit
    indices = [Index(value = ["habitId", "userId"], unique = true)]
)
data class Streak(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0, // Corresponds to streak_id

    val habitId: Int,
    val userId: Int,

    var currentStreak: Int, // NN
    var bestStreak: Int,    // NN
    var lastCompletedDate: Long // NN, timestamp for the start of the day
)