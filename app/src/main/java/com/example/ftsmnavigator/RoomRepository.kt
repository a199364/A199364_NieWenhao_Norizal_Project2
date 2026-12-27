
package com.example.ftsmnavigator

import kotlinx.coroutines.flow.Flow

class RoomRepository(
    private val roomDao: RoomDao
) {

    // Observe all rooms stored in the database
    val allRooms: Flow<List<RoomEntity>> =
        roomDao.getAllRooms()

    // Insert a new room into the database
    suspend fun insertRoom(room: RoomEntity) {
        roomDao.insertRoom(room)
    }

    // Delete a room using its database ID
    suspend fun deleteRoom(roomId: Int) {
        roomDao.deleteRoom(roomId)
    }
}
