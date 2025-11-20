package com.example.habittrackerapp.data.model // Or your preferred package

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "User") // Matches the table name from the image
data class User(
    @PrimaryKey
    val userId: Int,
    val username: String,
    val email: String,
    val passwordHash: String,
    val registrationDate: Date,
    val themePreference: String?,
    val notificationsEnabled: Boolean
)