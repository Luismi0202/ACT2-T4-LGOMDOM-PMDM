package com.example.act2_t4_pmdm_mapsapi.ui.screens

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.MaterialTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SensorsScreen(
    context: Context,
    onBackClick: () -> Unit
) {
    val sensorManager = remember {
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }

    var accelerometerX by remember { mutableFloatStateOf(0f) }
    var accelerometerY by remember { mutableFloatStateOf(0f) }
    var accelerometerZ by remember { mutableFloatStateOf(0f) }

    var gyroscopeX by remember { mutableFloatStateOf(0f) }
    var gyroscopeY by remember { mutableFloatStateOf(0f) }
    var gyroscopeZ by remember { mutableFloatStateOf(0f) }

    var lightLevel by remember { mutableFloatStateOf(0f) }

    var hasGyroscope by remember { mutableStateOf(true) }

    val sensorEventListener = remember {
        object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                event?.let {
                    when (it.sensor.type) {
                        Sensor.TYPE_ACCELEROMETER -> {
                            accelerometerX = it.values[0]
                            accelerometerY = it.values[1]
                            accelerometerZ = it.values[2]
                        }
                        Sensor.TYPE_GYROSCOPE -> {
                            gyroscopeX = it.values[0]
                            gyroscopeY = it.values[1]
                            gyroscopeZ = it.values[2]
                        }
                        Sensor.TYPE_LIGHT -> {
                            lightLevel = it.values[0]
                        }
                    }
                }
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }
    }

    DisposableEffect(Unit) {
        val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        val gyroscope = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
        val light = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)

        hasGyroscope = gyroscope != null

        accelerometer?.let {
            sensorManager.registerListener(sensorEventListener, it, SensorManager.SENSOR_DELAY_NORMAL)
        }
        gyroscope?.let {
            sensorManager.registerListener(sensorEventListener, it, SensorManager.SENSOR_DELAY_GAME)
        }
        light?.let {
            sensorManager.registerListener(sensorEventListener, it, SensorManager.SENSOR_DELAY_NORMAL)
        }

        onDispose {
            sensorManager.unregisterListener(sensorEventListener)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Sensores del Dispositivo") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF2196F3)
                ),
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            Icons.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SensorSection(
                title = "Acelerómetro",
                x = accelerometerX,
                y = accelerometerY,
                z = accelerometerZ,
                unit = "m/s²",
                color = Color(0xFFFF6B6B)
            )

            if (hasGyroscope) {
                SensorSection(
                    title = "Giroscopio",
                    x = gyroscopeX,
                    y = gyroscopeY,
                    z = gyroscopeZ,
                    unit = "rad/s",
                    color = Color(0xFF4ECDC4)
                )
            } else {
                Text(
                    text = "Giroscopio no disponible en este dispositivo",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }

            LightSensorSection(
                title = "Sensor de Luz",
                lightLevel = lightLevel,
                color = Color(0xFFFFD93D)
            )
        }
    }
}

@Composable
fun SensorSection(
    title: String,
    x: Float,
    y: Float,
    z: Float,
    unit: String,
    color: Color
) {
    Column {
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )

        Spacer(modifier = Modifier.height(8.dp))

        SensorValueCard(
            axis = "X",
            value = x,
            unit = unit,
            color = color.copy(alpha = 0.3f)
        )

        SensorValueCard(
            axis = "Y",
            value = y,
            unit = unit,
            color = color.copy(alpha = 0.3f)
        )

        SensorValueCard(
            axis = "Z",
            value = z,
            unit = unit,
            color = color.copy(alpha = 0.3f)
        )
    }
}

@Composable
fun SensorValueCard(
    axis: String,
    value: Float,
    unit: String,
    color: Color
) {
    val animatedValue by animateFloatAsState(
        targetValue = value,
        animationSpec = tween(500),
        label = "SensorValue"
    )

    val animatedColor by animateColorAsState(
        targetValue = color,
        animationSpec = tween(500),
        label = "SensorColor"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(animatedColor)
            .padding(12.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Eje $axis:",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = String.format("%.2f %s", animatedValue, unit),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun LightSensorSection(
    title: String,
    lightLevel: Float,
    color: Color
) {
    Column {
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )

        Spacer(modifier = Modifier.height(8.dp))

        val animatedValue by animateFloatAsState(
            targetValue = lightLevel,
            animationSpec = tween(500),
            label = "LightValue"
        )

        val animatedColor by animateColorAsState(
            targetValue = color.copy(alpha = 0.3f),
            animationSpec = tween(500),
            label = "LightColor"
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(animatedColor)
                .padding(12.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Intensidad de Luz:",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = String.format("%.1f lux", animatedValue),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
