// In: data/local/StreakDao.kt (or your DAO package)
package com.example.habittrackerapp.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.habittrackerapp.data.model.Streak
import kotlinx.coroutines.flow.Flow

@Dao
interface StreakDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE) // Good for create or update if PK is known or index conflict
    suspend fun insertOrUpdateStreak(streak: Streak)

    // Alternatively, separate insert and update
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertStreak(streak: Streak): Long // Returns new rowId, or -1 if ignored

    @Update
    suspend fun updateStreak(streak: Streak)

    @Query("SELECT * FROM streaks WHERE habitId = :habitId AND userId = :userId LIMIT 1")
    fun getStreakForHabitAndUser(habitId: Int, userId: Int): Flow<Streak?>

    @Query("SELECT * FROM streaks WHERE habitId = :habitId AND userId = :userId LIMIT 1")
    suspend fun getStreakForHabitAndUserSync(habitId: Int, userId: Int): Streak?

    @Query("DELETE FROM streaks WHERE habitId = :habitId AND userId = :userId")
    suspend fun deleteStreakForHabitAndUser(habitId: Int, userId: Int)

    // You might add queries for all streaks for a user, etc.
}