package com.example.habittrackerapp.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.habittrackerapp.data.model.Completion
import kotlinx.coroutines.flow.Flow

@Dao
interface CompletionDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCompletion(completion: Completion)

    @Query("DELETE FROM completions WHERE habitId = :habitId AND completionDate = :completionDate")
    suspend fun deleteCompletion(habitId: Int, completionDate: Long)

    @Query("SELECT * FROM completions WHERE habitId = :habitId ORDER BY completionDate DESC")
    fun getCompletionsForHabit(habitId: Int): Flow<List<Completion>>

    @Query("SELECT * FROM completions WHERE habitId = :habitId ORDER BY completionDate ASC")
    suspend fun getCompletionsForHabitSync(habitId: Int): List<Completion>

    @Query("SELECT COUNT(*) FROM completions WHERE habitId = :habitId")
    suspend fun getCompletionCountForHabit(habitId: Int): Int
}