
package com.example.ftsmnavigator

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val context = LocalContext.current.applicationContext

    // Room Database
    val factory = remember(context) {

        val database = AppDatabase.getDatabase(context)

        val repository = RoomRepository(
            database.roomDao()
        )

        RoomViewModelFactory(repository)
    }

    val roomViewModel: RoomViewModel = viewModel(
        factory = factory
    )

    // Project 2: Firebase Repository
    val firebaseRepository = remember {
        FirebaseRepository()
    }

    NavHost(
        navController = navController,
        startDestination = "map"
    ) {

        // ======================================
        // Screen 1: Map
        // ======================================
        composable("map") {

            MapScreen(
                savedRooms = roomViewModel.savedRooms,

                onPlacesClick = {
                    navController.navigate("places")
                },

                onRoomSelected = { room ->
                    roomViewModel.selectRoom(room)
                    navController.navigate("details")
                }
            )
        }

        // ======================================
        // Screen 2: Places
        // ======================================
        composable("places") {

            PlacesScreen(
                savedRooms = roomViewModel.savedRooms,

                onRoomClick = { room ->
                    roomViewModel.selectRoom(room)
                    navController.navigate("details")
                },

                onBackClick = {
                    navController.popBackStack()
                },

                onAddClick = {
                    navController.navigate("add_place")
                },

                onSavedClick = {
                    navController.navigate("saved_places")
                },

                onSensorClick = {
                    navController.navigate("sensor")
                },

                onWeatherClick = {
                    navController.navigate("weather")
                }
            )
        }

        // ======================================
        // Screen 3: Room Details
        // ======================================
        composable("details") {

            RoomDetailsScreen(
                room = roomViewModel.selectedRoom,

                onBackClick = {
                    navController.popBackStack()
                },

                onMapClick = {
                    navController.navigate("map") {

                        popUpTo("map") {
                            inclusive = false
                        }

                        launchSingleTop = true
                    }
                }
            )
        }

        // ======================================
        // Screen 4: Add Place
        // ======================================
        composable("add_place") {

            AddPlaceScreen(
                onSaveClick = { newRoom ->

                    // Save to local Room Database
                    roomViewModel.addRoom(newRoom)

                    navController.navigate("saved_places") {

                        popUpTo("add_place") {
                            inclusive = true
                        }

                        launchSingleTop = true
                    }
                },

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // ======================================
        // Screen 5: Saved Places
        // ======================================
        composable("saved_places") {

            SavedPlacesScreen(
                rooms = roomViewModel.savedRooms,

                onRoomClick = { room ->
                    roomViewModel.selectRoom(room)
                    navController.navigate("details")
                },

                onAddClick = {
                    navController.navigate("add_place")
                },

                onBackClick = {
                    navController.popBackStack()
                },

                // Upload to Firebase Firestore
                onUploadClick = { onResult ->

                    firebaseRepository.uploadRooms(
                        rooms = roomViewModel.savedRooms.toList(),
                        onResult = onResult
                    )
                }
            )
        }

        // ======================================
        // Screen 6: Motion Sensor
        // ======================================
        composable("sensor") {

            SensorScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // ======================================
        // Screen 7: Campus Weather
        // ======================================
        composable("weather") {

            WeatherScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
