package com.example.habittrackerapp.data.dao

import androidx.room.Dao
import androidx.room.Query
import com.example.habittrackerapp.data.model.Achievement
import kotlinx.coroutines.flow.Flow

@Dao
interface AchievementDao : BaseDao<Achievement> {
    @Query("SELECT * FROM achievement WHERE achievementId = :achievementId")
    fun getAchievementById(achievementId: Int): Flow<Achievement?>

    @Query("SELECT * FROM achievement ORDER BY name ASC")
    fun getAllAchievements(): Flow<List<Achievement>>

    @Query("DELETE FROM achievement WHERE achievementId = :achievementId")
    suspend fun deleteAchievementById(achievementId: Int)

    @Query("SELECT * FROM achievement WHERE name LIKE '%' || :searchQuery || '%' ORDER BY name ASC")
    fun searchAchievementsByName(searchQuery: String): Flow<List<Achievement>>
}