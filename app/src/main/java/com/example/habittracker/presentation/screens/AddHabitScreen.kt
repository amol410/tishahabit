package com.example.habittracker.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.habittracker.presentation.ui.theme.PastelBeige
import com.example.habittracker.presentation.ui.theme.PastelMint
import com.example.habittracker.presentation.ui.theme.PastelSoftBlue
import com.example.habittracker.presentation.ui.theme.PastelSoftGreen
import com.example.habittracker.presentation.ui.theme.PastelSoftOrange
import com.example.habittracker.presentation.ui.theme.PastelSoftPurple

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddHabitScreen(
    name: String,
    colorHex: String,
    reminderTime: String?,
    onNameChange: (String) -> Unit,
    onColorChange: (String) -> Unit,
    onReminderTimeChange: (String?) -> Unit,
    onSave: () -> Unit,
    onBack: () -> Unit
) {
    var showTimePicker by remember { mutableStateOf(false) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp) // 16dp horizontal padding as required
            .padding(top = 24.dp),       // 24dp top padding
        verticalArrangement = Arrangement.spacedBy(24.dp) // 24dp vertical spacing between sections
    ) {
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
                text = "Add New Habit",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
        }
        
        // Name input
        OutlinedTextField(
            value = name,
            onValueChange = onNameChange,
            label = { Text("Habit Name") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        
        // Color picker
        Text(
            text = "Color Tag",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Medium
        )
        
        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(getColorOptions()) { color ->
                ColorItem(
                    color = color,
                    isSelected = color == colorHex,
                    onClick = { onColorChange(color) }
                )
            }
        }
        
        // Time picker
        Text(
            text = "Reminder Time",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Medium
        )
        
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showTimePicker = true },
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            ),
            shape = MaterialTheme.shapes.small
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp), // 16dp internal padding
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = reminderTime ?: "Set reminder time",
                    color = if (reminderTime != null) MaterialTheme.colorScheme.onSurface
                           else MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                if (reminderTime != null) {
                    Icon(
                        imageVector = Icons.Default.Done,
                        contentDescription = "Reminder set",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
        
        // Save button
        Button(
            onClick = onSave,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            enabled = name.isNotBlank()
        ) {
            Text("Save Habit")
        }
    }
    
    // Time picker dialog (simplified for this example)
    if (showTimePicker) {
        TimePickerDialog(
            onDismiss = { showTimePicker = false },
            onTimeSelected = { hour, minute ->
                onReminderTimeChange("${hour.toString().padStart(2, '0')}:${minute.toString().padStart(2, '0')}")
                showTimePicker = false
            }
        )
    }
}

@Composable
fun ColorItem(
    color: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val colorValue = Color(android.graphics.Color.parseColor(color))
    
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(RoundedCornerShape(12.dp)) // 12dp rounded corners for consistency
            .background(colorValue)
            .clickable { onClick() }
            .border(
                width = if (isSelected) 3.dp else 1.dp,
                color = if (isSelected) MaterialTheme.colorScheme.primary 
                        else MaterialTheme.colorScheme.outline,
                shape = RoundedCornerShape(12.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        if (isSelected) {
            Icon(
                imageVector = Icons.Default.Done,
                contentDescription = "Selected",
                tint = Color.White
            )
        }
    }
}

@Composable
fun TimePickerDialog(
    onDismiss: () -> Unit,
    onTimeSelected: (Int, Int) -> Unit
) {
    var hour by remember { mutableIntStateOf(8) }
    var minute by remember { mutableIntStateOf(0) }
    
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Set Reminder Time") },
        text = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                // Hour picker (simplified)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Hour", style = MaterialTheme.typography.labelLarge)
                    Text("$hour", style = MaterialTheme.typography.headlineMedium)
                    Row {
                        IconButton(onClick = { if (hour > 0) hour-- }) {
                            Text("-", style = MaterialTheme.typography.headlineMedium)
                        }
                        IconButton(onClick = { if (hour < 23) hour++ }) {
                            Text("+", style = MaterialTheme.typography.headlineMedium)
                        }
                    }
                }
                
                Spacer(modifier = Modifier.width(32.dp))
                
                Text(":", style = MaterialTheme.typography.headlineMedium)
                
                Spacer(modifier = Modifier.width(32.dp))
                
                // Minute picker (simplified)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Minute", style = MaterialTheme.typography.labelLarge)
                    Text("${minute.toString().padStart(2, '0')}", style = MaterialTheme.typography.headlineMedium)
                    Row {
                        IconButton(onClick = { if (minute > 0) minute -= 5 }) {
                            Text("-", style = MaterialTheme.typography.headlineMedium)
                        }
                        IconButton(onClick = { if (minute < 55) minute += 5 }) {
                            Text("+", style = MaterialTheme.typography.headlineMedium)
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onTimeSelected(hour, minute) }
            ) {
                Text("Set")
            }
        },
        dismissButton = {
            Button(
                onClick = onDismiss
            ) {
                Text("Cancel")
            }
        }
    )
}

fun getColorOptions(): List<String> {
    return listOf(
        "#81C784", // PastelSoftGreen
        "#A8E6CF", // PastelMint
        "#F3E5AB", // PastelBeige
        "#81D4FA", // PastelSoftBlue
        "#B39DDB", // PastelSoftPurple
        "#FFAB91", // PastelSoftOrange
        "#FFCCBC", // PastelSoftRed (light coral)
        "#CE93D8"  // PastelSoftPurple variant
    )
}