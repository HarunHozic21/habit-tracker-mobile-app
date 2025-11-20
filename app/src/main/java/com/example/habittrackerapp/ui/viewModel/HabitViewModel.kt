package com.example.habittrackerapp.ui.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittrackerapp.data.model.Habit // Assuming this is your Habit model
import com.example.habittrackerapp.data.repository.HabitsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HabitViewModel @Inject constructor(
    private val habitsRepository: HabitsRepository,
) : ViewModel() {

    private val _allHabits = MutableLiveData<List<Habit>>()
    val allHabits: LiveData<List<Habit>> get() = _allHabits

    private val _selectedHabit = MutableLiveData<Habit?>()
    val selectedHabit: LiveData<Habit?> get() = _selectedHabit

    init {
        viewModelScope.launch {
            habitsRepository.getAllHabits().collectLatest { habitsList ->
                _allHabits.value = habitsList
            }
        }
    }

    fun loadAllHabits() {
        viewModelScope.launch {
            habitsRepository.getAllHabits().collectLatest { habitsList ->
                _allHabits.value = habitsList
            }
        }
    }

    fun getHabitById(habitId: Int) {
        viewModelScope.launch {
            habitsRepository.getHabitById(habitId).collectLatest { habit ->
                _selectedHabit.value = habit
            }
        }
    }

    fun addHabit(habit: Habit) {
        viewModelScope.launch {
            habitsRepository.insert(habit)
        }
    }

    fun updateHabit(habit: Habit) {
        viewModelScope.launch {
            habitsRepository.update(habit)
        }
    }

    fun deleteHabit(habit: Habit) {
        viewModelScope.launch {
            habitsRepository.delete(habit)
            if (_selectedHabit.value?.id == habit.id) {
                _selectedHabit.value = null
            }
        }
    }

    fun onClearSelectedHabit() {
        _selectedHabit.value = null
    }
}
