package com.example.habittrackerapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "achievement")
data class Achievement (
    @PrimaryKey(autoGenerate = true)
    val achievementId: Int = 0,
    val name : String,
    val description: String,
    val criteriaDetails: String,
    val iconUrl : String
)