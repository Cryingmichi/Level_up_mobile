package com.example.level_up.data.remote

import com.example.level_up.data.model.Producto
import retrofit2.http.GET

interface ApiService {
    // Hemos quitado el código largo (el hash) para que el link sea PERMANENTE.
    // Ahora apunta directo a 'productos_gamer.json' sin importar la versión.
    @GET("Cryingmichi/4a6f91aac26892f59089eddb0af386e2/raw/productos_gamer.json")
    suspend fun getProductos(): List<Producto>
}