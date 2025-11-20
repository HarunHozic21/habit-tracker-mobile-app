package com.example.habittrackerapp.data.repository

import com.example.habittrackerapp.data.dao.AchievementDao
import com.example.habittrackerapp.data.model.Achievement
import kotlinx.coroutines.flow.Flow

class AchievementRepository(private val achievementDao: AchievementDao) : BaseRepository<Achievement> {

    override suspend fun insert(achievement: Achievement) {
        achievementDao.insert(achievement)
    }

    override suspend fun update(achievement: Achievement) {
        achievementDao.update(achievement)
    }

    override suspend fun delete(achievement: Achievement) {
        achievementDao.delete(achievement)
    }

    fun getAchievementById(achievementId: Int): Flow<Achievement?> {
        return achievementDao.getAchievementById(achievementId)
    }

    fun getAllAchievements(): Flow<List<Achievement>> {
        return achievementDao.getAllAchievements()
    }

    suspend fun deleteAchievementById(achievementId: Int) {
        achievementDao.deleteAchievementById(achievementId)
    }

    fun searchAchievementsByName(searchQuery: String): Flow<List<Achievement>> {
        return achievementDao.searchAchievementsByName(searchQuery)
    }
}
