package com.example.habittracker.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

@Dao
interface HabitDao {
    @Query("SELECT * FROM habits ORDER BY id DESC")
    fun getAllHabits(): Flow<List<HabitEntity>>

    @Query("SELECT * FROM habits WHERE id = :id")
    suspend fun getHabitById(id: Long): HabitEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHabit(habit: HabitEntity): Long

    @Update
    suspend fun updateHabit(habit: HabitEntity)

    @Delete
    suspend fun deleteHabit(habit: HabitEntity)

    @Query("SELECT * FROM habit_completions WHERE habit_id = :habitId AND date = :date")
    suspend fun getCompletionForDate(habitId: Long, date: LocalDate): HabitCompletionEntity?

    @Query("SELECT * FROM habit_completions WHERE habit_id = :habitId AND date BETWEEN :startDate AND :endDate ORDER BY date")
    suspend fun getCompletionsForPeriod(habitId: Long, startDate: LocalDate, endDate: LocalDate): List<HabitCompletionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCompletion(completion: HabitCompletionEntity)

    @Query("UPDATE habits SET current_streak = :streak WHERE id = :habitId")
    suspend fun updateCurrentStreak(habitId: Long, streak: Int)

    @Query("UPDATE habits SET longest_streak = :longestStreak WHERE id = :habitId")
    suspend fun updateLongestStreak(habitId: Long, longestStreak: Int)
}