package com.example.act2_t4_pmdm_mapsapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.act2_t4_pmdm_mapsapi.ui.screens.StoresListScreen
import com.example.act2_t4_pmdm_mapsapi.ui.screens.MapsScreen
import com.example.act2_t4_pmdm_mapsapi.ui.screens.SensorsScreen
import com.example.act2_t4_pmdm_mapsapi.ui.theme.ACT2T4PMDMMAPSAPITheme
import com.example.act2_t4_pmdm_mapsapi.utils.SoundManager

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val soundManager = SoundManager(this)

        setContent {
            ACT2T4PMDMMAPSAPITheme {
                val navController = rememberNavController()
                AppNavigation(navController = navController, soundManager = soundManager, context = this)
            }
        }
    }
}

@Composable
fun AppNavigation(
    navController: NavHostController,
    soundManager: SoundManager,
    context: android.content.Context
) {
    NavHost(
        navController = navController,
        startDestination = "stores"
    ) {
        composable("stores") {
            StoresListScreen(
                context = context,
                soundManager = soundManager,
                onNavigateToMap = { navController.navigate("maps") },
                onNavigateToSensors = { navController.navigate("sensors") }
            )
        }

        composable("maps") {
            MapsScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable("sensors") {
            SensorsScreen(
                context = context,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}