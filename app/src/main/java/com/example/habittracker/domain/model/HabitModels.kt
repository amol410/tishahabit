package com.example.habittracker.domain.model

import java.time.LocalDate

data class Habit(
    val id: Long = 0,
    val name: String,
    val colorHex: String,
    val reminderTime: String?, // Format: "HH:mm"
    val createdAt: LocalDate = LocalDate.now(),
    val currentStreak: Int = 0,
    val longestStreak: Int = 0
)

data class HabitCompletion(
    val habitId: Long,
    val date: LocalDate,
    val completed: Boolean
)