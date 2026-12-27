
package com.example.ftsmnavigator

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AddPlaceScreen(
    onSaveClick: (Room) -> Unit,
    onBackClick: () -> Unit
) {

    var roomName by remember {
        mutableStateOf("")
    }

    var building by remember {
        mutableStateOf("")
    }

    var floor by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        Text(
            text = "Add New Place",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Enter room information to add a new place.",
            style = MaterialTheme.typography.bodyMedium
        )

        OutlinedTextField(
            value = roomName,
            onValueChange = {
                roomName = it
            },
            label = {
                Text("Room Name")
            },
            placeholder = {
                Text("Example: Room 05")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = building,
            onValueChange = {
                building = it
            },
            label = {
                Text("Building")
            },
            placeholder = {
                Text("Example: Block A")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = floor,
            onValueChange = {
                floor = it
            },
            label = {
                Text("Floor")
            },
            placeholder = {
                Text("Example: Ground Floor")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Button(
            onClick = {
                val newRoom = Room(
                    name = roomName.trim(),
                    building = building.trim(),
                    floor = floor.trim()
                )

                onSaveClick(newRoom)
            },
            enabled = roomName.isNotBlank() &&
                    building.isNotBlank() &&
                    floor.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Place")
        }

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
