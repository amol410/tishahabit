package com.example.habittracker.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittracker.data.repository.HabitRepository
import com.example.habittracker.domain.model.Habit
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate

class HabitDetailViewModel(private val repository: HabitRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(HabitDetailUiState())
    val uiState = _uiState.asStateFlow()

    fun loadHabit(habitId: Long) {
        viewModelScope.launch {
            val habit = repository.getHabitById(habitId)?.toDomainModel()
            if (habit != null) {
                val completions = repository.getCompletionsForPeriod(
                    habitId,
                    LocalDate.now().minusDays(7),
                    LocalDate.now()
                )
                _uiState.value = HabitDetailUiState(
                    habit = habit,
                    completions = completions.map { it.toDomainModel() }
                )
            }
        }
    }
}

data class HabitDetailUiState(
    val habit: Habit? = null,
    val completions: List<com.example.habittracker.domain.model.HabitCompletion> = emptyList()
)