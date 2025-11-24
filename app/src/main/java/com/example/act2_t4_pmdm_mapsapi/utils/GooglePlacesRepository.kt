package com.example.act2_t4_pmdm_mapsapi.utils

import android.content.Context
import com.example.act2_t4_pmdm_mapsapi.api.GooglePlacesService
import com.example.act2_t4_pmdm_mapsapi.api.GooglePlacesAPI
import com.example.act2_t4_pmdm_mapsapi.model.Store
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class GooglePlacesRepository(context: Context) {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://maps.googleapis.com/maps/api/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val placesService = retrofit.create(GooglePlacesService::class.java)

    suspend fun fetchPhotoUrlForStore(
        store: Store,
        apiKey: String
    ): String? {
        return try {
            // Buscar por nombre y ubicación
            val response = placesService.textSearch(
                query = "${store.nombre}, ${store.calle}",
                apiKey = apiKey
            )

            if (response.status == "OK" && response.results.isNotEmpty()) {
                val place = response.results.first()
                place.photos?.firstOrNull()?.let { photo ->
                    GooglePlacesAPI.buildPhotoUrl(photo.photoReference, apiKey)
                }
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun fetchPhotosForStores(
        stores: List<Store>,
        apiKey: String
    ): List<Store> {
        return stores.map { store ->
            val photoUrl = fetchPhotoUrlForStore(store, apiKey)
            store.copy(fotoUrl = photoUrl)
        }
    }
}

