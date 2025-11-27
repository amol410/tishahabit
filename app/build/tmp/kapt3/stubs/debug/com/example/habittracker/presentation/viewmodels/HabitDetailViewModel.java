package com.example.habittracker.presentation.viewmodels;

import androidx.lifecycle.ViewModel;
import com.example.habittracker.data.repository.HabitRepository;
import com.example.habittracker.domain.model.Habit;
import java.time.LocalDate;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0010"}, d2 = {"Lcom/example/habittracker/presentation/viewmodels/HabitDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/example/habittracker/data/repository/HabitRepository;", "(Lcom/example/habittracker/data/repository/HabitRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/habittracker/presentation/viewmodels/HabitDetailUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadHabit", "", "habitId", "", "app_debug"})
public final class HabitDetailViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.habittracker.data.repository.HabitRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.habittracker.presentation.viewmodels.HabitDetailUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.habittracker.presentation.viewmodels.HabitDetailUiState> uiState = null;
    
    public HabitDetailViewModel(@org.jetbrains.annotations.NotNull()
    com.example.habittracker.data.repository.HabitRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.habittracker.presentation.viewmodels.HabitDetailUiState> getUiState() {
        return null;
    }
    
    public final void loadHabit(long habitId) {
    }
}