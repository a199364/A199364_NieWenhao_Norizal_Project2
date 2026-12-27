
package com.example.ftsmnavigator

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun SavedPlacesScreen(
    rooms: List<Room>,
    onRoomClick: (Room) -> Unit,
    onAddClick: () -> Unit,
    onBackClick: () -> Unit,
    onUploadClick: ((Boolean, String) -> Unit) -> Unit
) {

    var isUploading by remember {
        mutableStateOf(false)
    }

    var uploadMessage by remember {
        mutableStateOf("")
    }

    var uploadSuccess by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(16.dp)
    ) {

        Text(
            text = "Saved Places",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF173C68)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Rooms saved in the local Room Database",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Total Saved Rooms: ${rooms.size}",
            style = MaterialTheme.typography.labelLarge,
            color = Color(0xFF2B9ED8)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Add New Place
        Button(
            onClick = onAddClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2B9ED8)
            )
        ) {
            Text("Add New Place")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Project 2: Upload to Firebase Firestore
        Button(
            onClick = {

                isUploading = true
                uploadMessage = ""

                onUploadClick { success, message ->

                    isUploading = false
                    uploadSuccess = success
                    uploadMessage = message
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = rooms.isNotEmpty() && !isUploading,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF173C68)
            )
        ) {

            if (isUploading) {

                CircularProgressIndicator(
                    modifier = Modifier.size(18.dp),
                    color = Color.White,
                    strokeWidth = 2.dp
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text("Uploading...")

            } else {

                Text("Upload to Cloud")
            }
        }

        // Upload result
        if (uploadMessage.isNotEmpty()) {

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (uploadSuccess) {
                        Color(0xFFE3F4E8)
                    } else {
                        Color(0xFFFFEBEE)
                    }
                )
            ) {

                Text(
                    text = uploadMessage,
                    modifier = Modifier.padding(14.dp),
                    color = if (uploadSuccess) {
                        Color(0xFF246B3B)
                    } else {
                        Color(0xFFB00020)
                    },
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        HorizontalDivider()

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Local Saved Rooms",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (rooms.isEmpty()) {

            Text(
                text = "No saved places yet. Add a new room to get started.",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.weight(1f))

        } else {

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                items(rooms) { room ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onRoomClick(room)
                            },
                        shape = RoundedCornerShape(14.dp)
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text(
                                text = room.name,
                                style =
                                    MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(
                                modifier = Modifier.height(4.dp)
                            )

                            Text(
                                text =
                                    "${room.building} · ${room.floor}",
                                style =
                                    MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
