package com.example.habittrackerapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "category")
data class Category (
    @PrimaryKey(autoGenerate = true)
    val categoryId: Int = 0,
    val userId: Int,
    val name: String
)