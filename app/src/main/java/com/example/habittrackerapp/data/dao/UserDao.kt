package com.example.habittrackerapp.data.dao

import androidx.room.Dao
import androidx.room.Query
import com.example.habittrackerapp.data.model.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao : BaseDao<User> {

    @Query("SELECT * FROM User WHERE userId = :userId")
    fun getUserById(userId: Int): Flow<User?>

    @Query("SELECT * FROM User WHERE username = :username")
    fun getUserByUsername(username: String): Flow<User?>

    @Query("SELECT * FROM User")
    fun getAllUsers(): Flow<List<User>>

}