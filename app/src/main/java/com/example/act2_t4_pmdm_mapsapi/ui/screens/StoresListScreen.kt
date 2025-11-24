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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.act2_t4_pmdm_mapsapi.model.Store
import com.example.act2_t4_pmdm_mapsapi.ui.components.StoreCard
import com.example.act2_t4_pmdm_mapsapi.utils.SoundManager
import com.example.act2_t4_pmdm_mapsapi.utils.GooglePlacesRepository
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.tasks.await

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoresListScreen(
    context: Context,
    soundManager: SoundManager,
    onNavigateToMap: () -> Unit,
    onNavigateToSensors: () -> Unit
) {
     val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }
    var nearbyStores by remember { mutableStateOf<List<Store>>(emptyList()) }
    val composableContext = LocalContext.current

    LaunchedEffect(Unit) {
        try {
            // Obtener tiendas cercanas ordenadas
            var stores = com.example.act2_t4_pmdm_mapsapi.model.storesData.take(5)
            try {
                val location = fusedLocationClient.lastLocation.await()
                if (location != null) {
                    val allStores = com.example.act2_t4_pmdm_mapsapi.model.storesData
                    stores = allStores
                        .sortedBy { store ->
                            val dx = store.latitud - location.latitude
                            val dy = store.longitud - location.longitude
                            Math.sqrt(dx * dx + dy * dy)
                        }
                        .take(5)
                }
            } catch (e: SecurityException) {
                // Usar tiendas por defecto si hay error de ubicación
            }

            // Intentar cargar imágenes de Google Places API
            // IMPORTANTE: El usuario debe configurar su API key en strings.xml o como variable de entorno
            val apiKey = try {
                composableContext.resources.getString(
                    composableContext.resources.getIdentifier("google_maps_api_key", "string", composableContext.packageName)
                )
            } catch (e: Exception) {
                ""  // Si no hay API key configurada, simplemente usar las imágenes locales
            }

            if (apiKey.isNotEmpty()) {
                try {
                    val repository = GooglePlacesRepository(composableContext)
                    nearbyStores = repository.fetchPhotosForStores(stores, apiKey)
                } catch (e: Exception) {
                    // Si falla la obtención de fotos, usar las tiendas sin URLs
                    e.printStackTrace()
                    nearbyStores = stores
                }
            } else {
                // Si no hay API key, usar las tiendas sin URLs
                nearbyStores = stores
            }
        } catch (e: Exception) {
            nearbyStores = com.example.act2_t4_pmdm_mapsapi.model.storesData.take(5)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tiendas cerca de ti") },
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
            items(nearbyStores) { store ->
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
