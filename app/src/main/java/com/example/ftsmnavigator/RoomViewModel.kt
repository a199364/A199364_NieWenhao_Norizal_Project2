
package com.example.ftsmnavigator

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class RoomViewModel(
    private val repository: RoomRepository
) : ViewModel() {

    // Currently selected room
    var selectedRoom by mutableStateOf<Room?>(null)
        private set

    // Rooms loaded from Room Database
    val savedRooms = mutableStateListOf<Room>()

    init {
        // Listen for database updates
        viewModelScope.launch {
            repository.allRooms.collect { entities ->

                savedRooms.clear()

                savedRooms.addAll(
                    entities.map { entity ->
                        Room(
                            name = entity.name,
                            building = entity.building,
                            floor = entity.floor
                        )
                    }
                )
            }
        }
    }

    // Select a room for Room Details
    fun selectRoom(room: Room) {
        selectedRoom = room
    }

    // Clear selected room
    fun clearSelection() {
        selectedRoom = null
    }

    // Save a new room to Room Database
    fun addRoom(room: Room) {

        viewModelScope.launch {

            val entity = RoomEntity(
                name = room.name,
                building = room.building,
                floor = room.floor
            )

            repository.insertRoom(entity)
        }
    }
}

// Factory for creating RoomViewModel
class RoomViewModelFactory(
    private val repository: RoomRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(
                RoomViewModel::class.java
            )
        ) {
            return RoomViewModel(repository) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}
