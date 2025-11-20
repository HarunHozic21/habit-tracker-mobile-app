package com.example.habittrackerapp.data.dao

import androidx.room.Dao
import androidx.room.Query
import com.example.habittrackerapp.data.model.Habit
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao : BaseDao<Habit> {

    @Query("SELECT * FROM habits ORDER BY id ASC")
    fun getAllHabits(): Flow<List<Habit>>

    @Query("SELECT * FROM habits WHERE id = :id")
    fun getHabitById(id: Int): Flow<Habit?>

    @Query("DELETE FROM habits WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("SELECT COUNT(*) FROM habits")
    suspend fun getHabitsCount(): Int

    @Query("SELECT * FROM habits WHERE isCompleted = 1")
    fun getCompletedHabits(): Flow<List<Habit>>

    @Query("SELECT * FROM habits WHERE isCompleted = 0")
    fun getIncompleteHabits(): Flow<List<Habit>>
}