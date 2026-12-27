
package com.example.ftsmnavigator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ftsmnavigator.ui.theme.AppTheme

// UKM-inspired colours
private val UkmBlue = Color(0xFF2B9ED8)
private val UkmRed = Color(0xFFD71F27)
private val UkmYellow = Color(0xFFF2C317)
private val DarkBlue = Color(0xFF173C68)
private val MutedBlue = Color(0xFFE8F3FA)

// Sample rooms displayed on the original floor plan.
// These are demonstration data, not verified FTSM locations.
val sampleRooms = listOf(
    Room("Room 01", "Block A", "Ground Floor"),
    Room("Room 02", "Block A", "Ground Floor"),
    Room("Room 03", "Block A", "Ground Floor"),
    Room("Room 04", "Block A", "Ground Floor")
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppTheme(
                darkTheme = false,
                dynamicColor = false
            ) {
                AppNavigation()
            }
        }
    }
}

// Main map page
@Composable
fun FTSMScreen(
    savedRooms: List<Room> = emptyList(),
    onPlacesClick: () -> Unit = {}
) {

    var showAboutDialog by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .systemBarsPadding()
    ) {

        Header()

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Button(
                onClick = onPlacesClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = UkmBlue,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "View All Places",
                    fontWeight = FontWeight.Bold
                )
            }

            // Search both sample rooms and added rooms
            RoomSearchCard(savedRooms = savedRooms)

            BuildingSelector()

            FloorSelector()

            IndoorMapCard()

            MapLegendCard()
        }

        BottomNavigation(
            onPlacesClick = onPlacesClick,
            onAboutClick = {
                showAboutDialog = true
            }
        )
    }

    if (showAboutDialog) {
        AlertDialog(
            onDismissRequest = {
                showAboutDialog = false
            },
            title = {
                Text(
                    text = "About FTSM Navigator",
                    color = DarkBlue
                )
            },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "FTSM Navigator",
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "An indoor navigation prototype for the Faculty of Information Science and Technology (FTSM), Universiti Kebangsaan Malaysia."
                    )

                    Text(
                        text = "SDG 11: Sustainable Cities and Communities."
                    )

                    Text(
                        text = "Users can browse rooms, search for places, add new rooms and view saved room information."
                    )

                    Text(
                        text = "The floor plan is illustrative and does not represent verified building locations."
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showAboutDialog = false
                    }
                ) {
                    Text("Close")
                }
            }
        )
    }
}

// Header
@Composable
fun Header() {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(UkmBlue)
            .padding(
                horizontal = 20.dp,
                vertical = 18.dp
            )
    ) {

        Text(
            text = "FTSM Navigator",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = DarkBlue
        )

        Text(
            text = "UKM · Smart Campus · SDG 11",
            style = MaterialTheme.typography.bodyMedium,
            color = DarkBlue
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(5.dp)
        ) {

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(UkmRed)
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(UkmYellow)
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.White)
            )
        }
    }
}

// Search room - Project 1 shared data integration
@Composable
fun RoomSearchCard(
    savedRooms: List<Room>
) {

    var roomName by remember {
        mutableStateOf("")
    }

    var searchResult by remember {
        mutableStateOf("")
    }

    var matchedRoom by remember {
        mutableStateOf<Room?>(null)
    }

    var expanded by remember {
        mutableStateOf(false)
    }

    // Combine original rooms and user-added rooms
    val allRooms = sampleRooms + savedRooms

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            Text(
                text = "Find a Room",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = DarkBlue
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = roomName,
                onValueChange = {
                    roomName = it
                },
                label = {
                    Text("Search Room")
                },
                placeholder = {
                    Text("Example: Room 05")
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {

                    val input = roomName.trim()

                    val found = allRooms.firstOrNull { room ->
                        room.name.equals(
                            input,
                            ignoreCase = true
                        )
                    }

                    matchedRoom = found

                    searchResult = when {

                        input.isEmpty() ->
                            "Please enter a room name."

                        found != null ->
                            "${found.name} found in ${found.building}, ${found.floor}."

                        else ->
                            "Room not found. Please try again."
                    }

                    expanded = false
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = UkmRed,
                    contentColor = Color.White
                )
            ) {
                Text("Search")
            }
        }
    }

    if (searchResult.isNotEmpty()) {

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(
                    enabled = matchedRoom != null
                ) {
                    expanded = !expanded
                }
                .animateContentSize(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MutedBlue
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 2.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "SEARCH RESULT",
                    style = MaterialTheme.typography.labelMedium,
                    color = DarkBlue
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = searchResult,
                    style = MaterialTheme.typography.bodyLarge,
                    color = DarkBlue
                )

                val room = matchedRoom

                if (room != null) {

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = if (expanded) {
                            "Tap to hide details ▲"
                        } else {
                            "Tap to view details ▼"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = UkmRed
                    )

                    if (expanded) {

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Building: ${room.building}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = DarkBlue
                        )

                        Text(
                            text = "Floor: ${room.floor}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = DarkBlue
                        )

                        Text(
                            text = "Room: ${room.name}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = DarkBlue
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Note: The floor plan is illustrative. Newly added rooms do not automatically appear on the map.",
                            style = MaterialTheme.typography.bodySmall,
                            color = DarkBlue
                        )
                    }
                }
            }
        }
    }
}

// Building selector - prototype visual
@Composable
fun BuildingSelector() {

    Column {

        Text(
            text = "Select Building",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = DarkBlue
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            SelectionBox(
                label = "Block A",
                selected = true,
                modifier = Modifier.weight(1f)
            )

            SelectionBox(
                label = "Block B",
                selected = false,
                modifier = Modifier.weight(1f)
            )

            SelectionBox(
                label = "Block C",
                selected = false,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

// Floor selector - prototype visual
@Composable
fun FloorSelector() {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        Text(
            text = "Floor",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = DarkBlue
        )

        Spacer(modifier = Modifier.height(8.dp))

        listOf("G", "1", "2", "3").forEach { floor ->

            SelectionBox(
                label = floor,
                selected = floor == "G",
                modifier = Modifier.width(43.dp)
            )
        }
    }
}

// Selection box
@Composable
fun SelectionBox(
    label: String,
    selected: Boolean,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .height(38.dp)
            .background(
                color = if (selected) {
                    UkmYellow
                } else {
                    MaterialTheme.colorScheme.surfaceVariant
                },
                shape = RoundedCornerShape(10.dp)
            ),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = DarkBlue,
            fontWeight = if (selected) {
                FontWeight.Bold
            } else {
                FontWeight.Normal
            }
        )
    }
}

// Original sample indoor floor plan
@Composable
fun IndoorMapCard() {

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {

            Text(
                text = "Sample Floor Plan",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = DarkBlue
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
                    .aspectRatio(1.25f)
            ) {

                Image(
                    painter = painterResource(
                        R.drawable.floor_plan
                    ),
                    contentDescription = "Illustrative indoor floor plan",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.FillBounds
                )

                Column(
                    modifier = Modifier.fillMaxSize()
                ) {

                    Row(
                        modifier = Modifier.weight(1f)
                    ) {

                        RoomLabel(
                            name = "Room 01",
                            modifier = Modifier.weight(1f)
                        )

                        RoomLabel(
                            name = "Room 02",
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(0.5f),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = "Corridor",
                            color = DarkBlue,
                            style = MaterialTheme.typography.labelMedium
                        )
                    }

                    Row(
                        modifier = Modifier.weight(1f)
                    ) {

                        RoomLabel(
                            name = "Room 03",
                            modifier = Modifier.weight(1f)
                        )

                        RoomLabel(
                            name = "Room 04",
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            Text(
                text = "Illustrative map · Not to scale",
                modifier = Modifier.fillMaxWidth(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

// Room label on sample map
@Composable
fun RoomLabel(
    name: String,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier.fillMaxHeight(),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = name,
            color = DarkBlue,
            style = MaterialTheme.typography.labelMedium
        )
    }
}

// Map legend
@Composable
fun MapLegendCard() {

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {

            Text(
                text = "Map Legend",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = DarkBlue
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                LegendItem(
                    label = "Teaching",
                    color = Color(0xFFD8E6F8)
                )

                LegendItem(
                    label = "Study",
                    color = Color(0xFFDBEADC)
                )

                LegendItem(
                    label = "Others",
                    color = Color(0xFFF1E4CC)
                )
            }
        }
    }
}

// Legend item
@Composable
fun LegendItem(
    label: String,
    color: Color
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {

        Box(
            modifier = Modifier
                .size(14.dp)
                .background(
                    color = color,
                    shape = RoundedCornerShape(4.dp)
                )
        )

        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = DarkBlue
        )
    }
}

// Functional bottom navigation
@Composable
fun BottomNavigation(
    onPlacesClick: () -> Unit,
    onAboutClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(vertical = 11.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {

        NavigationItem(
            icon = "▤",
            label = "Map",
            selected = true,
            onClick = {}
        )

        NavigationItem(
            icon = "⌕",
            label = "Places",
            selected = false,
            onClick = onPlacesClick
        )

        NavigationItem(
            icon = "ⓘ",
            label = "About",
            selected = false,
            onClick = onAboutClick
        )
    }
}

// Clickable bottom navigation item
@Composable
fun NavigationItem(
    icon: String,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(
                horizontal = 24.dp,
                vertical = 4.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = icon,
            color = if (selected) UkmRed else DarkBlue,
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = label,
            color = if (selected) UkmRed else DarkBlue,
            style = MaterialTheme.typography.labelMedium
        )
    }
}

// Preview
@Preview(showBackground = true)
@Composable
fun FTSMPreview() {

    AppTheme(
        darkTheme = false,
        dynamicColor = false
    ) {
        FTSMScreen()
    }
}
