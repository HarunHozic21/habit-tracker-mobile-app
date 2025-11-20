package com.example.habittrackerapp.data.dao

import androidx.room.Dao
import androidx.room.Query
import com.example.habittrackerapp.data.model.Category
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryDao : BaseDao<Category> {
    @Query("SELECT * FROM category WHERE categoryId = :categoryId")
    fun getCategoryById(categoryId: Int): Flow<Category?>

    @Query("SELECT * FROM category ORDER BY name ASC")
    fun getAllCategories(): Flow<List<Category>>

    @Query("DELETE FROM category WHERE categoryId = :categoryId")
    suspend fun deleteCategoryById(categoryId: Int)

    @Query("SELECT * FROM category WHERE name LIKE '%' || :searchQuery || '%' ORDER BY name ASC")
    fun searchCategoriesByName(searchQuery: String): Flow<List<Category>>

}