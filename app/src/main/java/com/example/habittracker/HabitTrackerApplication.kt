package com.example.habittracker

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.habittracker.data.database.HabitDatabase
import com.example.habittracker.data.repository.HabitRepository

class HabitTrackerApplication : Application() {
    private val database by lazy { HabitDatabase.getDatabase(this) }
    val repository by lazy { HabitRepository(database.habitDao()) }
}