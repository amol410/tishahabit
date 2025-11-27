package com.example.habittracker.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.habittracker.HabitTrackerApplication
import com.example.habittracker.presentation.screens.*
import com.example.habittracker.presentation.viewmodels.*

@Suppress("UNCHECKED_CAST")
fun <VM : ViewModel> viewModelFactory(initializer: () -> VM): ViewModelProvider.Factory {
    return object : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return initializer() as T
        }
    }
}

@Composable
fun HabitTrackerNavigation(app: HabitTrackerApplication) {
    val navController = rememberNavController()
    
    val habitRepository = app.repository
    
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") { 
            val viewModel: HomeViewModel = viewModel(
                factory = viewModelFactory { HomeViewModel(habitRepository) }
            )
            
            HomeScreen(
                habits = viewModel.uiState.value.habits,
                onAddHabitClick = { navController.navigate("add_habit") },
                onHabitClick = { habitId -> navController.navigate("habit_detail/$habitId") },
                onToggleHabit = { habitId -> viewModel.toggleHabitCompletion(habitId) }
            )
        }
        
        composable("add_habit") {
            val viewModel: AddHabitViewModel = viewModel(
                factory = viewModelFactory { AddHabitViewModel(habitRepository) }
            )
            
            AddHabitScreen(
                name = viewModel.uiState.value.name,
                colorHex = viewModel.uiState.value.colorHex,
                reminderTime = viewModel.uiState.value.reminderTime,
                onNameChange = { viewModel.setName(it) },
                onColorChange = { viewModel.setColor(it) },
                onReminderTimeChange = { viewModel.setReminderTime(it) },
                onSave = { 
                    viewModel.saveHabit()
                    navController.popBackStack() 
                },
                onBack = { navController.popBackStack() }
            )
        }
        
        composable("habit_detail/{habitId}") { backStackEntry ->
            val viewModel: HabitDetailViewModel = viewModel(
                factory = viewModelFactory { HabitDetailViewModel(habitRepository) }
            )
            
            val habitId = backStackEntry.arguments?.getString("habitId")?.toLongOrNull() ?: 0L
            
            LaunchedEffect(habitId) {
                viewModel.loadHabit(habitId)
            }
            
            HabitDetailScreen(
                habit = viewModel.uiState.value.habit,
                completions = viewModel.uiState.value.completions,
                onBack = { navController.popBackStack() }
            )
        }
        
        composable("analytics") {
            AnalyticsScreen(
                onBack = { navController.popBackStack() }
            )
        }
        
        composable("settings") {
            SettingsScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}