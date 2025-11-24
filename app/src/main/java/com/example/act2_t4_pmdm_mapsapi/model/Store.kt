package com.example.act2_t4_pmdm_mapsapi.model

import androidx.annotation.DrawableRes
import com.example.act2_t4_pmdm_mapsapi.R

data class Store(
    val id: Int,
    val nombre: String,
    val calle: String,
    val productoPrincipal: String,
    val latitud: Double,
    val longitud: Double,
    val descripcion: String,
    val oferta: Boolean,
    @DrawableRes val foto: Int,
    val fotoUrl: String? = null  // URL de foto desde Google Places
)

val storesData = listOf(
    Store(
        id = 1,
        nombre = "Mercadería Local",
        calle = "Calle Ancha, 42",
        productoPrincipal = "Frutas y Verduras",
        latitud = 36.5333,
        longitud = -6.2667,
        descripcion = "Tienda especializada en productos frescos locales de la región de Cádiz. Ofrecemos frutas y verduras de temporada, directamente de productores locales.",
        oferta = true,
        foto = R.drawable.ic_launcher_foreground
    ),
    Store(
        id = 2,
        nombre = "Tapería Casa Miguel",
        calle = "Plaza San Juan de Dios, 15",
        productoPrincipal = "Jamón Ibérico",
        latitud = 36.5280,
        longitud = -6.2749,
        descripcion = "Auténtica tapería con jamón ibérico de la mejor calidad. Ambiente tradicional gaditano con vistas al puerto.",
        oferta = false,
        foto = R.drawable.ic_launcher_foreground
    ),
    Store(
        id = 3,
        nombre = "Tienda de Artesanía",
        calle = "Calle Sacramento, 28",
        productoPrincipal = "Artesanías Locales",
        latitud = 36.5320,
        longitud = -6.2680,
        descripcion = "Tienda artesanal con productos únicos hechos a mano por maestros locales. Cerámica, textiles y objetos de decoración.",
        oferta = true,
        foto = R.drawable.ic_launcher_foreground
    ),
    Store(
        id = 4,
        nombre = "Tienda de Moda El Corte",
        calle = "Avenida Campo del Sur, 35",
        productoPrincipal = "Ropa y Accesorios",
        latitud = 36.5350,
        longitud = -6.2850,
        descripcion = "Tienda de moda con las últimas tendencias en ropa, calzado y accesorios. Marcas nacionales e internacionales.",
        oferta = true,
        foto = R.drawable.ic_launcher_foreground
    ),
    Store(
        id = 5,
        nombre = "Pastelería Santa María",
        calle = "Calle Doctor Marañón, 12",
        productoPrincipal = "Pastelería Artesanal",
        latitud = 36.5400,
        longitud = -6.2700,
        descripcion = "Pastelería tradicional con más de 50 años. Especialistas en dulces y pasteles artesanales. Todos los productos elaborados diariamente.",
        oferta = false,
        foto = R.drawable.ic_launcher_foreground
    ),
    Store(
        id = 6,
        nombre = "Librería Cultural",
        calle = "Calle Columela, 5",
        productoPrincipal = "Libros y Revistas",
        latitud = 36.5380,
        longitud = -6.2550,
        descripcion = "Librería independiente con amplio catálogo de libros, revistas, cómics y material de papelería. Zona de cafetería.",
        oferta = true,
        foto = R.drawable.ic_launcher_foreground
    ),
    Store(
        id = 7,
        nombre = "Óptica Visión Clara",
        calle = "Plaza Mina, 8",
        productoPrincipal = "Gafas y Lentes",
        latitud = 36.5360,
        longitud = -6.2620,
        descripcion = "Centro óptico moderno con servicio de optometría. Colección de gafas de sol, graduadas y accesorios visuales.",
        oferta = false,
        foto = R.drawable.ic_launcher_foreground
    ),
    Store(
        id = 8,
        nombre = "Farmacia Central",
        calle = "Calle Sopranis, 18",
        productoPrincipal = "Medicamentos y Salud",
        latitud = 36.5430,
        longitud = -6.2580,
        descripcion = "Farmacia con servicio de consultoría sanitaria. Venta de medicamentos, productos de higiene y suplementos.",
        oferta = true,
        foto = R.drawable.ic_launcher_foreground
    )
)
