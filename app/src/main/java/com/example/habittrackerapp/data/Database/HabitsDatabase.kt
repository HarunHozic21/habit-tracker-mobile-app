package com.example.habittrackerapp.data.Database 

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.habittrackerapp.data.converters.DateConverter
import com.example.habittrackerapp.data.dao.AchievementDao
import com.example.habittrackerapp.data.dao.CategoryDao
import com.example.habittrackerapp.data.dao.CompletionDao
import com.example.habittrackerapp.data.dao.HabitDao
import com.example.habittrackerapp.data.dao.StreakDao 
import com.example.habittrackerapp.data.dao.UserDao
import com.example.habittrackerapp.data.model.Achievement
import com.example.habittrackerapp.data.model.Category
import com.example.habittrackerapp.data.model.Completion
import com.example.habittrackerapp.data.model.Habit
import com.example.habittrackerapp.data.model.Streak 
import com.example.habittrackerapp.data.model.User

@TypeConverters(DateConverter::class) 
@Database(
    entities = [
        User::class,
        Habit::class,
        Achievement::class,
        Category::class,
        Completion::class,
        Streak::class 
    ],
    version = 3, 
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun habitDao(): HabitDao
    abstract fun categoryDao(): CategoryDao
    abstract fun achievementDao(): AchievementDao
    abstract fun userDao(): UserDao
    abstract fun completionDao(): CompletionDao
    abstract fun streakDao(): StreakDao 

    companion object {
        @Volatile
        private var Instance: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext, // Use applicationContext
                    AppDatabase::class.java,
                    "HabitsDatabase" 
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}