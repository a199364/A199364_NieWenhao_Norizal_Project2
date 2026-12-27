
package com.example.ftsmnavigator

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.util.Locale
import kotlin.math.abs

@Composable
fun SensorScreen(
    onBackClick: () -> Unit
) {

    val context = LocalContext.current

    val sensorManager = remember(context) {
        context.getSystemService(
            Context.SENSOR_SERVICE
        ) as SensorManager
    }

    val accelerometer = remember(sensorManager) {
        sensorManager.getDefaultSensor(
            Sensor.TYPE_ACCELEROMETER
        )
    }

    var xValue by remember { mutableFloatStateOf(0f) }
    var yValue by remember { mutableFloatStateOf(0f) }
    var zValue by remember { mutableFloatStateOf(0f) }

    // Register the accelerometer listener.
    // Unregister it when leaving this screen.
    DisposableEffect(sensorManager, accelerometer) {

        val listener = object : SensorEventListener {

            override fun onSensorChanged(
                event: SensorEvent
            ) {

                if (event.sensor.type ==
                    Sensor.TYPE_ACCELEROMETER
                ) {

                    xValue = event.values[0]
                    yValue = event.values[1]
                    zValue = event.values[2]
                }
            }

            override fun onAccuracyChanged(
                sensor: Sensor?,
                accuracy: Int
            ) {
                // No special handling required.
            }
        }

        if (accelerometer != null) {
            sensorManager.registerListener(
                listener,
                accelerometer,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        }

        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }

    val motionStatus = when {

        abs(xValue) > 4f ->
            "Phone tilted sideways"

        abs(yValue) > 4f ->
            "Phone tilted vertically"

        abs(zValue) > 7f ->
            "Phone is nearly flat"

        else ->
            "Phone is moving or tilted"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F7FB))
            .systemBarsPadding()
            .padding(20.dp),
        verticalArrangement =
            Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Motion Sensor",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF173C68)
        )

        Text(
            text = "FTSM Navigator · SDG 11",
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
                    Arrangement.spacedBy(14.dp)
            ) {

                Text(
                    text = "Accelerometer Data",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF173C68)
                )

                if (accelerometer == null) {

                    Text(
                        text = "Accelerometer is not available on this device.",
                        color = MaterialTheme.colorScheme.error
                    )

                } else {

                    SensorValueRow(
                        label = "X-Axis",
                        value = xValue
                    )

                    SensorValueRow(
                        label = "Y-Axis",
                        value = yValue
                    )

                    SensorValueRow(
                        label = "Z-Axis",
                        value = zValue
                    )
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFE5F2FA)
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement =
                    Arrangement.spacedBy(8.dp)
            ) {

                Text(
                    text = "Motion Status",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF173C68)
                )

                Text(
                    text = if (accelerometer != null) {
                        motionStatus
                    } else {
                        "Sensor unavailable"
                    },
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        Text(
            text = "Move or tilt your phone to observe changes in acceleration.",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2B9ED8)
            )
        ) {
            Text("Back to Map")
        }
    }
}

@Composable
fun SensorValueRow(
    label: String,
    value: Float
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement =
            Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = label,
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = String.format(
                Locale.US,
                "%.2f m/s²",
                value
            ),
            style = MaterialTheme.typography.titleMedium,
            color = Color(0xFF2B9ED8),
            fontWeight = FontWeight.Bold
        )
    }
}
