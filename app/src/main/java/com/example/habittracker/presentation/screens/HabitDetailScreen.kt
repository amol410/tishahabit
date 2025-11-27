package com.example.habittracker.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.habittracker.domain.model.Habit
import com.example.habittracker.domain.model.HabitCompletion
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HabitDetailScreen(
    habit: Habit?,
    completions: List<HabitCompletion>,
    onBack: () -> Unit
) {
    if (habit == null) return

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp) // 16dp horizontal padding
            .padding(top = 24.dp),       // 24dp top padding
        verticalArrangement = Arrangement.spacedBy(24.dp) // 24dp vertical spacing between sections
    ) {
        item {
            // Top app bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back"
                    )
                }
                
                Text(
                    text = "Habit Details",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
            }
        }
        
        item {
            // Habit info card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                shape = MaterialTheme.shapes.medium
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp), // 16dp internal padding
                    verticalArrangement = Arrangement.spacedBy(16.dp) // 16dp vertical spacing inside card
                ) {
                    // Habit name with color indicator
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(16.dp)
                                .clip(MaterialTheme.shapes.small)
                                .background(Color(android.graphics.Color.parseColor(habit.colorHex)))
                        )
                        
                        Text(
                            text = habit.name,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    
                    // Streak information
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        StreakCard(
                            title = "Current Streak",
                            value = habit.currentStreak.toString(),
                            color = MaterialTheme.colorScheme.primary
                        )
                        
                        StreakCard(
                            title = "Longest Streak",
                            value = habit.longestStreak.toString(),
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    
                    // Reminder time if set
                    if (!habit.reminderTime.isNullOrEmpty()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Reminder: ${habit.reminderTime}",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
        
        item {
            Text(
                text = "Recent Activity",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
        
        item {
            // Mini calendar view for recent days
            MiniCalendarView(completions = completions)
        }
    }
}

@Composable
fun StreakCard(
    title: String,
    value: String,
    color: Color
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = color.copy(alpha = 0.1f)
        ),
        shape = MaterialTheme.shapes.small
    ) {
        Column(
            modifier = Modifier.padding(12.dp), // 12dp internal padding
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = color
            )
            
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun MiniCalendarView(
    completions: List<HabitCompletion>
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp) // 8dp spacing between items
    ) {
        items(completions.size) { index ->
            val completion = completions[index]
            val date = completion.date.format(DateTimeFormatter.ofPattern("MMM dd, yyyy"))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = date,
                    style = MaterialTheme.typography.bodyLarge
                )
                
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(MaterialTheme.shapes.small)
                        .background(
                            if (completion.completed) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (completion.completed) {
                        androidx.compose.foundation.Canvas(
                            modifier = Modifier.size(12.dp),
                            onDraw = {
                                drawLine(
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    start = androidx.compose.ui.geometry.Offset(0f, size.height / 2),
                                    end = androidx.compose.ui.geometry.Offset(size.width / 3, size.height * 0.7f),
                                    strokeWidth = 3f
                                )
                                
                                drawLine(
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    start = androidx.compose.ui.geometry.Offset(size.width / 3, size.height * 0.7f),
                                    end = androidx.compose.ui.geometry.Offset(size.width, size.height * 0.3f),
                                    strokeWidth = 3f
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}