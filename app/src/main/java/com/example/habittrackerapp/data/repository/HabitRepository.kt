package com.example.habittrackerapp.data.repository

import android.util.Log
import com.example.habittrackerapp.data.dao.HabitDao
import com.example.habittrackerapp.data.dao.CompletionDao
import com.example.habittrackerapp.data.model.Habit
import com.example.habittrackerapp.data.model.Completion
import kotlinx.coroutines.flow.Flow

class HabitsRepository(
    private val habitsDao: HabitDao,
    private val completionDao: CompletionDao
) : BaseRepository<Habit> {

    override suspend fun insert(habit: Habit) {
        Log.d("HabitsRepository", "Inserting habit: ${habit.name}")
        habitsDao.insert(habit)
    }

    override suspend fun update(habit: Habit) {
        Log.d("HabitsRepository", "Updating habit: ${habit.name}")
        habitsDao.update(habit)
    }

    override suspend fun delete(habit: Habit) {
        Log.d("HabitsRepository", "Deleting habit: ${habit.name}")
        habitsDao.delete(habit)
    }

    fun getAllHabits(): Flow<List<Habit>> = habitsDao.getAllHabits()

    fun getHabitById(id: Int): Flow<Habit?> = habitsDao.getHabitById(id)

    fun getCompletedHabits(): Flow<List<Habit>> = habitsDao.getCompletedHabits()

    fun getIncompleteHabits(): Flow<List<Habit>> = habitsDao.getIncompleteHabits()

    suspend fun deleteById(id: Int) = habitsDao.deleteById(id)

    suspend fun getHabitsCount(): Int = habitsDao.getHabitsCount()

    // --- Completion Log specific methods ---
    suspend fun addHabitCompletionLog(habitId: Int, completionDate: Long, userId: Int, notes: String) {
        Log.d("HabitsRepository", "Adding completion log for habitId: $habitId, userId: $userId, date: $completionDate, notes: '$notes'")
        try {
            completionDao.insertCompletion(
                Completion(
                    habitId = habitId,
                    userId = userId,
                    completionDate = completionDate,
                    notes = notes
                )
            )
            Log.d("HabitsRepository", "Successfully added completion log for habitId: $habitId")
        } catch (e: Exception) {
            Log.e("HabitsRepository", "Error adding completion log for habitId: $habitId", e)
        }
    }

    suspend fun deleteCompletion(habitId: Int, completionDate: Long) {
        Log.d("HabitsRepository", "Deleting completion log for habitId: $habitId, date: $completionDate")
        try {
            completionDao.deleteCompletion(habitId, completionDate)
            Log.d("HabitsRepository", "Successfully deleted completion log for habitId: $habitId")
        } catch (e: Exception) {
            Log.e("HabitsRepository", "Error deleting completion log for habitId: $habitId", e)
        }
    }

    fun getCompletionsForHabit(habitId: Int): Flow<List<Completion>> {
        return completionDao.getCompletionsForHabit(habitId)
    }

    suspend fun getCompletionsForHabitSync(habitId: Int): List<Completion> {
        return completionDao.getCompletionsForHabitSync(habitId)
    }

    suspend fun getCompletionCountForHabit(habitId: Int): Int {
        return completionDao.getCompletionCountForHabit(habitId)
    }
}