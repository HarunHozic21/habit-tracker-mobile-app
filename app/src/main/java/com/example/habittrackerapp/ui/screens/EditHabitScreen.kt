package com.example.habittrackerapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.habittrackerapp.ui.viewModel.AppViewModelProvider
import com.example.habittrackerapp.ui.viewModel.EditHabitViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditHabitScreen(
    habitId: Int,
    viewModel: EditHabitViewModel = viewModel(factory = AppViewModelProvider.Factory),
    
    onNavigateBack: () -> Unit,
    onHabitUpdated: () -> Unit,
    onHabitDeleted: () -> Unit
) {

    val habitUiState by viewModel.habitUiState.collectAsState()

    LaunchedEffect(habitId) {
        viewModel.getHabit(habitId)
    }
    val habitDetails = habitUiState.habitDetails
    println("habitDetails =========@@@@@@@@@@@ $habitDetails")


    var habitName by remember { mutableStateOf("") }
    var habitDescription by remember { mutableStateOf("") }
    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(habitDetails) {
        habitName = habitDetails.name
        habitDescription = habitDetails.description
    }

    Scaffold(
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            Spacer(modifier = Modifier.height(24.dp))

            TextField(
                value = habitName,
                onValueChange = { habitName = it },
                label = { Text("Habit Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = habitDescription,
                onValueChange = { habitDescription = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Button(
                    onClick = {
                        habitDetails.name = habitName
                        habitDetails.description = habitDescription

                        println("|||||||| habitId: $habitId, name: $habitName, description: $habitDescription")


                        viewModel.updateHabit()
                        onHabitUpdated()
                    },
                    modifier = Modifier.weight(1f),
                    enabled = habitName.isNotBlank()
                ) {
                    Text("Update")
                }

                Button(
                    onClick = { showDeleteDialog = true },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete Habit",
                        modifier = Modifier.size(24.dp),
                        tint = MaterialTheme.colorScheme.background
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

        }

    }



    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete Habit?") },
            text = { Text("This action cannot be undone.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        println("DELETE DIALOG !!!!! $habitDetails")
                        viewModel.deleteHabit()
                        onHabitDeleted()
                    }
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDeleteDialog = false }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EditHabitPreview() {
    EditHabitScreen(
        habitId = 1,
        onNavigateBack = { },
        onHabitDeleted = { },
        onHabitUpdated = { }
    )
}
