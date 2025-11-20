// In: data/model/Completion.kt
package com.example.habittrackerapp.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "completions", // Renamed table
    foreignKeys = [ForeignKey(
        entity = Habit::class,
        parentColumns = ["id"],
        childColumns = ["habitId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index(value = ["habitId", "completionDate"], unique = true)]
)
data class Completion( // Renamed class
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val habitId: Int,
    val userId: Int,
    val completionDate: Long,
    val notes: String
    // Timestamp for the start of the day of completion
)