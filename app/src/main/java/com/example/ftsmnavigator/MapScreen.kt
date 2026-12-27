
package com.example.ftsmnavigator

import androidx.compose.runtime.Composable

@Composable
fun MapScreen(
    savedRooms: List<Room>,
    onPlacesClick: () -> Unit,
    onRoomSelected: (Room) -> Unit
) {

    FTSMScreen(
        savedRooms = savedRooms,
        onPlacesClick = onPlacesClick
    )

    // onRoomSelected is reserved for future
    // direct selection of rooms on the map.
}
