package com.example.habittrackerapp.ui.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittrackerapp.data.model.User
import com.example.habittrackerapp.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _currentUser = MutableLiveData<User?>()
    val currentUser: LiveData<User?> get() = _currentUser

    private val _allUsers = MutableLiveData<List<User>>()
    val allUsers: LiveData<List<User>> get() = _allUsers

    fun loadUserById(userId: Int) {
        viewModelScope.launch {
            userRepository.getUserById(userId).collectLatest { user ->
                _currentUser.value = user
            }
        }
    }

    fun loadUserByUsername(username: String) {
        viewModelScope.launch {
            userRepository.getUserByUsername(username).collectLatest { user ->
                _currentUser.value = user
            }
        }
    }

    fun loadAllUsers() {
        viewModelScope.launch {
            userRepository.getAllUsers().collectLatest { usersList ->
                _allUsers.value = usersList
            }
        }
    }

    fun addUser(user: User) {
        viewModelScope.launch {
            userRepository.insert(user)
        }
    }

    fun updateUser(user: User) {
        viewModelScope.launch {
            userRepository.update(user)
            if (_currentUser.value?.userId == user.userId) {
                _currentUser.value = user
            }
        }
    }

    fun deleteUser(user: User) {
        viewModelScope.launch {
            userRepository.delete(user)
            if (_currentUser.value?.userId == user.userId) {
                _currentUser.value = null
            }
        }
    }

    fun onClearCurrentUser() {
        _currentUser.value = null
    }
}
