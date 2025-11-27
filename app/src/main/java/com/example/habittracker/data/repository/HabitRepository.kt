package com.example.habittracker.data.repository

import com.example.habittracker.data.database.HabitDao
import com.example.habittracker.data.database.HabitEntity
import com.example.habittracker.data.database.HabitCompletionEntity
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class HabitRepository(private val habitDao: HabitDao) {
    fun getAllHabits(): Flow<List<HabitEntity>> = habitDao.getAllHabits()
    
    suspend fun getHabitById(id: Long): HabitEntity? = habitDao.getHabitById(id)
    
    suspend fun insertHabit(habit: HabitEntity): Long = habitDao.insertHabit(habit)
    
    suspend fun updateHabit(habit: HabitEntity) = habitDao.updateHabit(habit)
    
    suspend fun deleteHabit(habit: HabitEntity) = habitDao.deleteHabit(habit)
    
    suspend fun getCompletionForDate(habitId: Long, date: LocalDate): HabitCompletionEntity? = 
        habitDao.getCompletionForDate(habitId, date)
    
    suspend fun getCompletionsForPeriod(habitId: Long, startDate: LocalDate, endDate: LocalDate): List<HabitCompletionEntity> = 
        habitDao.getCompletionsForPeriod(habitId, startDate, endDate)
    
    suspend fun insertCompletion(completion: HabitCompletionEntity) = habitDao.insertCompletion(completion)
    
    suspend fun updateCurrentStreak(habitId: Long, streak: Int) = habitDao.updateCurrentStreak(habitId, streak)
    
    suspend fun updateLongestStreak(habitId: Long, longestStreak: Int) = habitDao.updateLongestStreak(habitId, longestStreak)
}