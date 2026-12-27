package com.example.ftsmnavigator

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.security.MessageDigest

class FirebaseRepository {

    private val auth = FirebaseAuth.getInstance()

    private val firestore = FirebaseFirestore.getInstance()

    fun uploadRooms(
        rooms: List<Room>,
        onResult: (Boolean, String) -> Unit
    ) {

        if (rooms.isEmpty()) {
            onResult(false, "No saved rooms to upload.")
            return
        }

        if (rooms.size > 500) {
            onResult(
                false,
                "Too many rooms for one upload."
            )
            return
        }

        val currentUser = auth.currentUser

        if (currentUser != null) {

            saveRoomsToCloud(
                userId = currentUser.uid,
                rooms = rooms,
                onResult = onResult
            )

        } else {

            // Sign in anonymously
            auth.signInAnonymously()
                .addOnSuccessListener { result ->

                    val userId = result.user?.uid

                    if (userId != null) {

                        saveRoomsToCloud(
                            userId = userId,
                            rooms = rooms,
                            onResult = onResult
                        )

                    } else {

                        onResult(
                            false,
                            "Anonymous login failed."
                        )
                    }
                }
                .addOnFailureListener { error ->

                    onResult(
                        false,
                        "Login error: ${error.message}"
                    )
                }
        }
    }

    private fun saveRoomsToCloud(
        userId: String,
        rooms: List<Room>,
        onResult: (Boolean, String) -> Unit
    ) {

        val collection = firestore
            .collection("users")
            .document(userId)
            .collection("rooms")

        val batch = firestore.batch()

        rooms.forEach { room ->

            // Create a stable ID to avoid duplicate
            // documents when uploading the same room.
            val roomKey = listOf(
                room.name.trim().lowercase(),
                room.building.trim().lowercase(),
                room.floor.trim().lowercase()
            ).joinToString("|")

            val digest = MessageDigest
                .getInstance("SHA-256")
                .digest(roomKey.toByteArray(Charsets.UTF_8))

            val documentId = digest.joinToString("") {
                "%02x".format(it)
            }

            val document = collection.document(documentId)

            val roomData = hashMapOf(
                "name" to room.name,
                "building" to room.building,
                "floor" to room.floor,
                "sdg" to "SDG 11",
                "source" to "FTSM Navigator"
            )

            batch.set(document, roomData)
        }

        // Upload all rooms as one batch.
        batch.commit()
            .addOnSuccessListener {

                onResult(
                    true,
                    "${rooms.size} room(s) uploaded successfully!"
                )
            }
            .addOnFailureListener { error ->

                onResult(
                    false,
                    "Upload failed: ${error.message}"
                )
            }
    }
}
