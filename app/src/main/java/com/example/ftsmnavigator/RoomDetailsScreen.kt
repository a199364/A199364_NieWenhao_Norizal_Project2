
package com.example.ftsmnavigator

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun RoomDetailsScreen(
    room: Room?,
    onBackClick: () -> Unit,
    onMapClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FB))
            .systemBarsPadding()
            .padding(16.dp)
    ) {

        Text(
            text = "Room Details",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF173C68)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                if (room != null) {

                    Text(
                        text = room.name,
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color(0xFF2B9ED8)
                    )

                    Spacer(Modifier.height(16.dp))

                    Text(
                        text = "Building: ${room.building}",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = "Floor: ${room.floor}",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Spacer(Modifier.height(16.dp))

                    Text(
                        text = "This room is located inside FTSM, UKM.",
                        style = MaterialTheme.typography.bodyMedium
                    )

                } else {

                    Text(
                        text = "No room selected.",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onMapClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFF2C317),
                contentColor = Color(0xFF173C68)
            )
        ) {
            Text("View on Map")
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
