
package com.example.ftsmnavigator

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun PlacesScreen(
    savedRooms: List<Room>,
    onRoomClick: (Room) -> Unit,
    onBackClick: () -> Unit,
    onAddClick: () -> Unit,
    onSavedClick: () -> Unit,
    onSensorClick: () -> Unit,
    onWeatherClick: () -> Unit
) {

    val allRooms = sampleRooms + savedRooms

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "FTSM Places",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF173C68)
        )

        Text(
            text = "Browse rooms and explore campus tools.",
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = "Total Rooms: ${allRooms.size}",
            style = MaterialTheme.typography.labelLarge,
            color = Color(0xFF2B9ED8)
        )

        allRooms.forEach { room ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        onRoomClick(room)
                    },
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = room.name,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "${room.building} · ${room.floor}",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    if (room in savedRooms) {

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "User Added",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFF2B9ED8)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onAddClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2B9ED8)
            )
        ) {
            Text("Add New Place")
        }

        OutlinedButton(
            onClick = onSavedClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("View Saved Places")
        }

        HorizontalDivider()

        Text(
            text = "Campus Tools",
            style = MaterialTheme.typography.titleMedium,
            color = Color(0xFF173C68)
        )

        // Sensor Integration
        Button(
            onClick = onSensorClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFF2C317),
                contentColor = Color(0xFF173C68)
            )
        ) {
            Text("Motion Sensor")
        }

        // Live REST API Integration
        Button(
            onClick = onWeatherClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2B9ED8)
            )
        ) {
            Text("Campus Weather")
        }

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Map")
        }
    }
}
