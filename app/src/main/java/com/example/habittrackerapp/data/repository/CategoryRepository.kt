package com.example.habittrackerapp.data.repository

import com.example.habittrackerapp.data.dao.CategoryDao
import com.example.habittrackerapp.data.model.Category
import kotlinx.coroutines.flow.Flow

class CategoryRepository(private val categoryDao: CategoryDao) : BaseRepository<Category> {
    override suspend fun insert(category: Category) {
        categoryDao.insert(category)
    }

    override suspend fun update(category: Category) {
        categoryDao.update(category)
    }

    override suspend fun delete(category: Category) {
        categoryDao.delete(category)
    }

    fun getCategoryById(categoryId: Int): Flow<Category?> {
        return categoryDao.getCategoryById(categoryId)
    }

    fun getAllCategories(): Flow<List<Category>> {
        return categoryDao.getAllCategories()
    }

    suspend fun deleteCategoryById(categoryId: Int) {
        categoryDao.deleteCategoryById(categoryId)
    }

    fun searchCategoriesByName(searchQuery: String): Flow<List<Category>> {
        return categoryDao.searchCategoriesByName(searchQuery)
    }
}
