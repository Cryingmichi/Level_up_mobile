package com.example.level_up.repository

import com.example.level_up.data.model.Producto
import com.example.level_up.data.remote.RetrofitInstance

// ⚠️ CAMBIO IMPORTANTE: Renombramos la clase a ProductoRepository
class ProductoRepository {

    // Función que obtiene los productos desde la API
    suspend fun getProductos(): List<Producto> {
        // ⚠️ CORRECCIÓN: Llamamos a .getProductos(), que es lo que creamos en ApiService
        return RetrofitInstance.api.getProductos()
    }
}