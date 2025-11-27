package com.example.habittracker.data.database;

import androidx.room.*;
import kotlinx.coroutines.flow.Flow;
import java.time.LocalDate;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J \u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u00a7@\u00a2\u0006\u0002\u0010\u0010J,\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u00a7@\u00a2\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\rH\u00a7@\u00a2\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u001c\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001eH\u00a7@\u00a2\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010!\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u001eH\u00a7@\u00a2\u0006\u0002\u0010\u001f\u00a8\u0006#"}, d2 = {"Lcom/example/habittracker/data/database/HabitDao;", "", "deleteHabit", "", "habit", "Lcom/example/habittracker/data/database/HabitEntity;", "(Lcom/example/habittracker/data/database/HabitEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllHabits", "Lkotlinx/coroutines/flow/Flow;", "", "getCompletionForDate", "Lcom/example/habittracker/data/database/HabitCompletionEntity;", "habitId", "", "date", "Ljava/time/LocalDate;", "(JLjava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCompletionsForPeriod", "startDate", "endDate", "(JLjava/time/LocalDate;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHabitById", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertCompletion", "completion", "(Lcom/example/habittracker/data/database/HabitCompletionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertHabit", "updateCurrentStreak", "streak", "", "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateHabit", "updateLongestStreak", "longestStreak", "app_debug"})
@androidx.room.Dao()
public abstract interface HabitDao {
    
    @androidx.room.Query(value = "SELECT * FROM habits ORDER BY id DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.habittracker.data.database.HabitEntity>> getAllHabits();
    
    @androidx.room.Query(value = "SELECT * FROM habits WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getHabitById(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.habittracker.data.database.HabitEntity> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertHabit(@org.jetbrains.annotations.NotNull()
    com.example.habittracker.data.database.HabitEntity habit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateHabit(@org.jetbrains.annotations.NotNull()
    com.example.habittracker.data.database.HabitEntity habit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteHabit(@org.jetbrains.annotations.NotNull()
    com.example.habittracker.data.database.HabitEntity habit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM habit_completions WHERE habit_id = :habitId AND date = :date")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCompletionForDate(long habitId, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate date, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.habittracker.data.database.HabitCompletionEntity> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM habit_completions WHERE habit_id = :habitId AND date BETWEEN :startDate AND :endDate ORDER BY date")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCompletionsForPeriod(long habitId, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate startDate, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.habittracker.data.database.HabitCompletionEntity>> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertCompletion(@org.jetbrains.annotations.NotNull()
    com.example.habittracker.data.database.HabitCompletionEntity completion, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE habits SET current_streak = :streak WHERE id = :habitId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateCurrentStreak(long habitId, int streak, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE habits SET longest_streak = :longestStreak WHERE id = :habitId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateLongestStreak(long habitId, int longestStreak, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}