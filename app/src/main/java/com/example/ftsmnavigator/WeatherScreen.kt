
package com.example.ftsmnavigator

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.util.Locale

data class CampusWeather(
    val temperature: Double,
    val humidity: Int,
    val windSpeed: Double,
    val weatherCode: Int,
    val updateTime: String
)

private suspend fun fetchCampusWeather(): CampusWeather =
    withContext(Dispatchers.IO) {

        // Approximate UKM Bangi campus coordinates
        val apiUrl =
            "https://api.open-meteo.com/v1/forecast" +
                    "?latitude=2.92" +
                    "&longitude=101.78" +
                    "&current=temperature_2m,relative_humidity_2m," +
                    "weather_code,wind_speed_10m" +
                    "&timezone=Asia%2FKuala_Lumpur"

        val connection = URL(apiUrl).openConnection()
                as HttpURLConnection

        try {
            connection.requestMethod = "GET"
            connection.connectTimeout = 10000
            connection.readTimeout = 10000

            if (connection.responseCode !in 200..299) {
                throw Exception(
                    "HTTP Error: ${connection.responseCode}"
                )
            }

            val response = connection.inputStream
                .bufferedReader()
                .use { it.readText() }

            val json = JSONObject(response)
            val current = json.getJSONObject("current")

            CampusWeather(
                temperature =
                    current.getDouble("temperature_2m"),

                humidity =
                    current.getInt("relative_humidity_2m"),

                windSpeed =
                    current.getDouble("wind_speed_10m"),

                weatherCode =
                    current.getInt("weather_code"),

                updateTime =
                    current.getString("time")
            )

        } finally {
            connection.disconnect()
        }
    }

private fun weatherDescription(code: Int): String {
    return when (code) {
        0 -> "Clear sky"
        1 -> "Mainly clear"
        2 -> "Partly cloudy"
        3 -> "Overcast"
        45, 48 -> "Foggy"
        51, 53, 55 -> "Drizzle"
        56, 57 -> "Freezing drizzle"
        61, 63, 65 -> "Rain"
        66, 67 -> "Freezing rain"
        71, 73, 75, 77 -> "Snow"
        80, 81, 82 -> "Rain showers"
        85, 86 -> "Snow showers"
        95, 96, 99 -> "Thunderstorm"
        else -> "Weather information available"
    }
}

@Composable
fun WeatherScreen(
    onBackClick: () -> Unit
) {

    var weather by remember {
        mutableStateOf<CampusWeather?>(null)
    }

    var isLoading by remember {
        mutableStateOf(true)
    }

    var errorMessage by remember {
        mutableStateOf<String?>(null)
    }

    var refreshCount by remember {
        mutableIntStateOf(0)
    }

    // Load weather from the Internet.
    // Reload whenever Refresh is clicked.
    LaunchedEffect(refreshCount) {

        isLoading = true
        errorMessage = null

        try {
            weather = fetchCampusWeather()
        } catch (e: Exception) {
            errorMessage =
                e.message ?: "Unable to load weather data."
        } finally {
            isLoading = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F7FB))
            .systemBarsPadding()
            .padding(20.dp),

        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Campus Weather",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF173C68)
        )

        Text(
            text = "UKM Bangi · SDG 11",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement =
                    Arrangement.spacedBy(16.dp)
            ) {

                Text(
                    text = "Live Weather Data",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF173C68)
                )

                if (isLoading) {

                    LinearProgressIndicator(
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text("Loading weather from API...")

                } else if (weather != null) {

                    val currentWeather = weather!!

                    Text(
                        text = String.format(
                            Locale.US,
                            "%.1f°C",
                            currentWeather.temperature
                        ),
                        style =
                            MaterialTheme.typography.displayMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2B9ED8)
                    )

                    Text(
                        text = weatherDescription(
                            currentWeather.weatherCode
                        ),
                        style =
                            MaterialTheme.typography.titleMedium
                    )

                    HorizontalDivider()

                    WeatherInfoRow(
                        label = "Humidity",
                        value =
                            "${currentWeather.humidity}%"
                    )

                    WeatherInfoRow(
                        label = "Wind Speed",
                        value = String.format(
                            Locale.US,
                            "%.1f km/h",
                            currentWeather.windSpeed
                        )
                    )

                    WeatherInfoRow(
                        label = "Updated",
                        value =
                            currentWeather.updateTime
                    )
                }

                if (errorMessage != null) {
                    Text(
                        text = "API Error: $errorMessage",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }

        Button(
            onClick = {
                refreshCount++
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2B9ED8)
            )
        ) {
            Text("Refresh Weather")
        }

        Text(
            text = "Weather data provided by Open-Meteo. " +
                    "Values represent the nearby weather model grid, " +
                    "not measurements from a campus weather station.",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray
        )

        Spacer(
            modifier = Modifier.weight(1f)
        )

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Places")
        }
    }
}

@Composable
private fun WeatherInfoRow(
    label: String,
    value: String
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement =
            Arrangement.SpaceBetween
    ) {

        Text(
            text = label,
            color = Color.DarkGray
        )

        Text(
            text = value,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF173C68)
        )
    }
}
