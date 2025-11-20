package com.example.habittrackerapp.data

import android.content.Context
import com.example.habittrackerapp.data.Database.AppDatabase // Your AppDatabase class
import com.example.habittrackerapp.data.repository.AchievementRepository // Assuming you have this
import com.example.habittrackerapp.data.repository.HabitsRepository

interface AppContainer {
    val habitsRepository: HabitsRepository
}

class AppContainerData(private val context: Context) : AppContainer {

    private val database: AppDatabase by lazy {
        AppDatabase.getDatabase(context)
    }

    override val habitsRepository: HabitsRepository by lazy {
        HabitsRepository(database.habitDao(), database.completionDao()) // <<< CORRECTED
    }
}