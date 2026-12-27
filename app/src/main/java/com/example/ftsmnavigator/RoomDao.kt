
package com.example.ftsmnavigator

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface RoomDao {

    // Add a room to the database
    @Insert
    suspend fun insertRoom(room: RoomEntity)

    // Get all saved rooms
    @Query("SELECT * FROM rooms ORDER BY id DESC")
    fun getAllRooms(): Flow<List<RoomEntity>>

    // Delete a room by ID
    @Query("DELETE FROM rooms WHERE id = :roomId")
    suspend fun deleteRoom(roomId: Int)
}
