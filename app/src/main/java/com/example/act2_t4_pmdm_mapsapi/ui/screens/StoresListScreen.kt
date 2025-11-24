package com.example.act2_t4_pmdm_mapsapi.ui.screens

import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.act2_t4_pmdm_mapsapi.model.Store
import com.example.act2_t4_pmdm_mapsapi.model.storesData
import com.example.act2_t4_pmdm_mapsapi.ui.components.StoreCard
import com.example.act2_t4_pmdm_mapsapi.utils.SoundManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoresListScreen(
    context: Context,
    soundManager: SoundManager,
    onNavigateToMap: () -> Unit,
    onNavigateToSensors: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tiendas de Cádiz") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF2196F3)
                ),
                actions = {
                    IconButton(onClick = onNavigateToMap) {
                        Icon(
                            Icons.Filled.LocationOn,
                            contentDescription = "Map",
                            tint = Color.White
                        )
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Info, contentDescription = "Sensors") },
                    label = { Text("Sensores") },
                    selected = false,
                    onClick = onNavigateToSensors
                )
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            items(storesData) { store ->
                StoreCard(
                    store = store,
                    onSwipeRight = {
                        soundManager.playCashRegisterSound()
                    },
                    onSwipeLeft = {
                        soundManager.playExplosionSound()
                    }
                )
            }
        }
    }
}

