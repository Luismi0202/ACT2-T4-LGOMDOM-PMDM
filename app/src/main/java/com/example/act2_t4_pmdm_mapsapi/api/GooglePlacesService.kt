package com.example.act2_t4_pmdm_mapsapi.api

import retrofit2.http.GET
import retrofit2.http.Query
import com.google.gson.annotations.SerializedName

// Data classes for Google Places API responses
data class PlacesResponse(
    @SerializedName("results")
    val results: List<PlaceResult> = emptyList(),
    @SerializedName("status")
    val status: String = ""
)

data class PlaceResult(
    @SerializedName("photos")
    val photos: List<PhotoReference>? = null,
    @SerializedName("name")
    val name: String = "",
    @SerializedName("place_id")
    val placeId: String = ""
)

data class PhotoReference(
    @SerializedName("photo_reference")
    val photoReference: String = "",
    @SerializedName("height")
    val height: Int = 0,
    @SerializedName("width")
    val width: Int = 0
)

// Retrofit interface for Google Places API
interface GooglePlacesService {
    @GET("place/nearbysearch/json")
    suspend fun nearbySearch(
        @Query("location") location: String,
        @Query("radius") radius: Int = 1500,
        @Query("type") type: String = "store",
        @Query("key") apiKey: String
    ): PlacesResponse

    @GET("place/textsearch/json")
    suspend fun textSearch(
        @Query("query") query: String,
        @Query("key") apiKey: String
    ): PlacesResponse
}

// Utility object for managing Google Places API
object GooglePlacesAPI {
    private const val BASE_URL = "https://maps.googleapis.com/maps/api/"

    // NOTE: El usuario debe configurar su propia API key de Google Maps
    // Esta se debe obtener de: https://console.cloud.google.com/
    // Las APIs requeridas son:
    // - Google Maps Platform (Maps, Routes & Places)
    // - Places API

    fun buildPhotoUrl(photoReference: String, apiKey: String, maxWidth: Int = 400): String {
        return "${BASE_URL}place/photo?maxwidth=$maxWidth&photo_reference=$photoReference&key=$apiKey"
    }
}

