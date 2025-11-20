package com.example.habittrackerapp.data.di

import android.content.Context
import androidx.room.Room
import com.example.habittrackerapp.data.Database.AppDatabase
import com.example.habittrackerapp.data.dao.AchievementDao
import com.example.habittrackerapp.data.dao.CategoryDao
import com.example.habittrackerapp.data.dao.HabitDao
import com.example.habittrackerapp.data.dao.UserDao
import com.example.habittrackerapp.data.dao.CompletionDao
import com.example.habittrackerapp.data.repository.AchievementRepository
import com.example.habittrackerapp.data.repository.CategoryRepository
import com.example.habittrackerapp.data.repository.HabitsRepository
import com.example.habittrackerapp.data.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "HabitsDatabase"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideHabitDao(appDatabase: AppDatabase): HabitDao {
        return appDatabase.habitDao()
    }

    @Provides
    @Singleton
    fun provideCategoryDao(appDatabase: AppDatabase): CategoryDao {
        return appDatabase.categoryDao()
    }

    @Provides
    @Singleton
    fun provideAchievementDao(appDatabase: AppDatabase): AchievementDao {
        return appDatabase.achievementDao()
    }

    @Provides
    @Singleton
    fun provideUserDao(appDatabase: AppDatabase): UserDao {
        return appDatabase.userDao()
    }

    @Provides
    @Singleton
    fun provideCompletionDao(appDatabase: AppDatabase): CompletionDao {
        return appDatabase.completionDao()
    }

    @Provides
    @Singleton
    fun provideHabitsRepository(
        habitDao: HabitDao,
        completionDao: CompletionDao
    ): HabitsRepository {
        return HabitsRepository(habitDao, completionDao)
    }

    @Provides
    @Singleton
    fun provideCategoryRepository(categoryDao: CategoryDao): CategoryRepository {
        return CategoryRepository(categoryDao)
    }

    @Provides
    @Singleton
    fun provideAchievementRepository(achievementDao: AchievementDao): AchievementRepository {
        return AchievementRepository(achievementDao)
    }

    @Provides
    @Singleton
    fun provideUserRepository(userDao: UserDao): UserRepository {
        return UserRepository(userDao)
    }
}