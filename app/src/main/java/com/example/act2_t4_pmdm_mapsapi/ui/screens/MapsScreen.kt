package com.example.act2_t4_pmdm_mapsapi.ui.screens

import android.os.Bundle
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.android.gms.maps.model.MarkerOptions
import com.example.act2_t4_pmdm_mapsapi.model.storesData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapsScreen(
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mapa de Tiendas") },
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
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            GoogleMapView()
        }
    }
}

@Composable
fun GoogleMapView() {
    val context = LocalContext.current
    val mapView = remember { MapView(context) }

    DisposableEffect(mapView) {
        mapView.onCreate(Bundle())
        mapView.onResume()

        onDispose {
            mapView.onPause()
            mapView.onDestroy()
        }
    }

    AndroidView(
        factory = { mapView },
        modifier = Modifier.fillMaxSize()
    ) {
        it.getMapAsync { googleMap ->
            setupMap(googleMap)
        }
    }
}

private fun setupMap(googleMap: GoogleMap) {
    val bounds = LatLngBounds.Builder()

    if (storesData.isEmpty()) {
        // Si no hay tiendas, centra en una posición por defecto (Cádiz)
        val cadiz = LatLng(36.5333, -6.2833)
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(cadiz, 13f))
        return
    }

    storesData.forEach { store ->
        val location = LatLng(store.latitud, store.longitud)
        googleMap.addMarker(
            MarkerOptions()
                .position(location)
                .title(store.nombre)
                .snippet(store.productoPrincipal)
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN))
        )
        bounds.include(location)
    }

    try {
        googleMap.moveCamera(
            CameraUpdateFactory.newLatLngBounds(
                bounds.build(),
                100
            )
        )
    } catch (e: Exception) {
        // Fallback: centrar en la primera tienda con un zoom razonable
        val first = storesData.first()
        val firstLatLng = LatLng(first.latitud, first.longitud)
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(firstLatLng, 15f))
    }
}
