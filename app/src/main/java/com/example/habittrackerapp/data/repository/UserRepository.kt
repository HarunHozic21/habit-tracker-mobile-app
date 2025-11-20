package com.example.habittrackerapp.data.repository

import com.example.habittrackerapp.data.dao.UserDao
import com.example.habittrackerapp.data.model.User
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserRepository constructor(
private val userDao: UserDao
) : BaseRepository<User> {

    override suspend fun insert(user: User) {
        userDao.insert(user)
    }

    override suspend fun update(user: User) {
        userDao.update(user)
    }

    override suspend fun delete(user: User) {
        userDao.delete(user)
    }

    fun getUserById(userId: Int): Flow<User?> {
        return userDao.getUserById(userId)
    }

    fun getUserByUsername(username: String): Flow<User?> {
        return userDao.getUserByUsername(username)
    }

    fun getAllUsers(): Flow<List<User>> {
        return userDao.getAllUsers()
    }
}
