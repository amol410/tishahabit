package com.example.habittracker.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.habittracker.data.repository.HabitRepository
import com.example.habittracker.domain.model.Habit
import com.example.habittracker.domain.model.HabitCompletion
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class HomeViewModel(private val repository: HabitRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadHabits()
    }

    private fun loadHabits() {
        viewModelScope.launch {
            repository.getAllHabits().collect { habits ->
                _uiState.value = _uiState.value.copy(
                    habits = habits.map { it.toDomainModel() },
                    isLoading = false
                )
            }
        }
    }

    fun toggleHabitCompletion(habitId: Long, date: LocalDate = LocalDate.now()) {
        viewModelScope.launch {
            val habit = repository.getHabitById(habitId)
            if (habit != null) {
                val currentCompletion = repository.getCompletionForDate(habitId, date)
                val isCompleted = currentCompletion?.completed ?: false
                
                // Create or update completion record
                val newCompletion = HabitCompletion(
                    habitId = habitId,
                    date = date,
                    completed = !isCompleted
                )
                repository.insertCompletion(newCompletion.toEntity())
                
                // Update streak
                val newStreak = calculateStreak(habitId)
                repository.updateCurrentStreak(habitId, newStreak)
                
                // Update longest streak if needed
                if (newStreak > habit.currentStreak) {
                    repository.updateLongestStreak(habitId, newStreak)
                }
                
                // Update UI state
                val updatedHabits = _uiState.value.habits.map { h ->
                    if (h.id == habitId) {
                        h.copy(currentStreak = newStreak)
                    } else {
                        h
                    }
                }
                _uiState.value = _uiState.value.copy(habits = updatedHabits)
            }
        }
    }

    private suspend fun calculateStreak(habitId: Long): Int {
        val allCompletions = repository.getCompletionsForPeriod(
            habitId,
            LocalDate.now().minusDays(365), // Look at last year to calculate streak
            LocalDate.now()
        )
        
        if (allCompletions.isEmpty()) return 0

        // Sort completions by date in descending order
        val sortedCompletions = allCompletions.sortedByDescending { it.date }
        
        var currentStreak = 0
        var currentDate = LocalDate.now()
        
        // Check if today was completed
        val todayCompletion = sortedCompletions.find { it.date == currentDate }
        
        // If today is completed, we start counting from today
        // If today is NOT completed, we check if yesterday was completed to keep the streak alive
        if (todayCompletion?.completed == true) {
            // Streak includes today
        } else {
            // Today not done yet. Check yesterday.
            currentDate = currentDate.minusDays(1)
            val yesterdayCompletion = sortedCompletions.find { it.date == currentDate }
            if (yesterdayCompletion?.completed != true) {
                return 0 // Neither today nor yesterday done, streak broken
            }
        }

        for (completion in sortedCompletions) {
            // Skip completions that are ahead of our current check date (e.g. if we skipped today)
            if (completion.date.isAfter(currentDate)) continue
            
            if (completion.date == currentDate && completion.completed) {
                currentStreak++
                currentDate = currentDate.minusDays(1)
            } else if (completion.date == currentDate && !completion.completed) {
                // If the current day wasn't completed, the streak is broken
                break
            } else if (completion.date.isBefore(currentDate)) {
                // Handle gaps in the completion history
                val daysBetween = ChronoUnit.DAYS.between(completion.date, currentDate).toInt() - 1
                if (daysBetween > 0) {
                    // There's a gap, so streak is broken
                    break
                }
                if (completion.completed) {
                    currentStreak++
                    currentDate = completion.date.minusDays(1)
                } else {
                    // Not completed, streak broken
                    break
                }
            }
        }
        
        return currentStreak
    }

    fun refreshHabits() {
        loadHabits()
    }
}

data class HomeUiState(
    val habits: List<Habit> = emptyList(),
    val isLoading: Boolean = true
)

// Extension function to convert entity to domain model
fun com.example.habittracker.data.database.HabitEntity.toDomainModel() = Habit(
    id = id,
    name = name,
    colorHex = colorHex,
    reminderTime = reminderTime,
    createdAt = createdAt,
    currentStreak = currentStreak,
    longestStreak = longestStreak
)

// Extension function to convert domain model to entity
fun Habit.toEntity() = com.example.habittracker.data.database.HabitEntity(
    id = id,
    name = name,
    colorHex = colorHex,
    reminderTime = reminderTime,
    createdAt = createdAt,
    currentStreak = currentStreak,
    longestStreak = longestStreak
)

// Extension function to convert domain model to entity
fun HabitCompletion.toEntity() = com.example.habittracker.data.database.HabitCompletionEntity(
    habitId = habitId,
    date = date,
    completed = completed
)