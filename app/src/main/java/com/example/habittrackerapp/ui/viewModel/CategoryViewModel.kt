package com.example.habittrackerapp.ui.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittrackerapp.data.model.Category
import com.example.habittrackerapp.data.repository.CategoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val categoryRepository: CategoryRepository
) : ViewModel() {

    private val _allCategories = MutableLiveData<List<Category>>()
    val allCategories: LiveData<List<Category>> get() = _allCategories

    private val _selectedCategory = MutableLiveData<Category?>()
    val selectedCategory: LiveData<Category?> get() = _selectedCategory

    private val _searchedCategories = MutableLiveData<List<Category>>()
    val searchedCategories: LiveData<List<Category>> get() = _searchedCategories

    init {
        viewModelScope.launch {
            categoryRepository.getAllCategories().collectLatest { categoriesList ->
                _allCategories.value = categoriesList
            }
        }
    }

    fun loadAllCategories() {
        viewModelScope.launch {
            categoryRepository.getAllCategories().collectLatest { categoriesList ->
                _allCategories.value = categoriesList
            }
        }
    }

    fun getCategoryById(categoryId: Int) {
        viewModelScope.launch {
            categoryRepository.getCategoryById(categoryId).collectLatest { category ->
                _selectedCategory.value = category
            }
        }
    }

    fun addCategory(category: Category) {
        viewModelScope.launch {
            categoryRepository.insert(category)
        }
    }

    fun updateCategory(category: Category) {
        viewModelScope.launch {
            categoryRepository.update(category)
        }
    }

    fun deleteCategory(category: Category) {
        viewModelScope.launch {
            categoryRepository.delete(category)
            if (_selectedCategory.value?.categoryId == category.categoryId) {
                _selectedCategory.value = null
            }
        }
    }

    fun deleteCategoryById(categoryId: Int) {
        viewModelScope.launch {
            categoryRepository.deleteCategoryById(categoryId)
            if (_selectedCategory.value?.categoryId == categoryId) {
                _selectedCategory.value = null
            }
        }
    }

    fun searchCategoriesByName(query: String) {
        viewModelScope.launch {
            if (query.isBlank()) {
                _searchedCategories.value = emptyList()
                return@launch
            }
            categoryRepository.searchCategoriesByName(query).collectLatest { categoriesList ->
                _searchedCategories.value = categoriesList
            }
        }
    }

    fun onClearSelectedCategory() {
        _selectedCategory.value = null
    }

    fun onClearSearch() {
        _searchedCategories.value = emptyList()
    }
}
