package com.example.habittracker.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittracker.data.repository.HabitRepository
import com.example.habittracker.domain.model.Habit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AddHabitViewModel(private val repository: HabitRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(AddHabitUiState())
    val uiState = _uiState.asStateFlow()

    fun setName(name: String) {
        _uiState.value = _uiState.value.copy(name = name)
    }

    fun setColor(colorHex: String) {
        _uiState.value = _uiState.value.copy(colorHex = colorHex)
    }

    fun setReminderTime(time: String?) {
        _uiState.value = _uiState.value.copy(reminderTime = time)
    }

    fun saveHabit() {
        viewModelScope.launch {
            val habit = Habit(
                name = _uiState.value.name,
                colorHex = _uiState.value.colorHex,
                reminderTime = _uiState.value.reminderTime
            )
            repository.insertHabit(habit.toEntity())
        }
    }
}

data class AddHabitUiState(
    val name: String = "",
    val colorHex: String = "#81C784", // Default mint green
    val reminderTime: String? = null
)