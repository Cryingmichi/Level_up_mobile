package com.example.level_up.data.repository

import android.util.Log
import com.example.level_up.data.dao.ProductoDao
import com.example.level_up.data.model.Producto
import com.example.level_up.data.remote.RetrofitInstance
import kotlinx.coroutines.flow.Flow

class ProductoRepository(private val productoDao: ProductoDao) {

    // La UI escucha siempre a la base de datos local
    val productos: Flow<List<Producto>> = productoDao.obtenerProductos()

    suspend fun obtenerProductoPorId(id: String): Producto? {
        return productoDao.obtenerProductoPorId(id)
    }

    suspend fun insertarProductos(lista: List<Producto>) {
        productoDao.insertarProductos(lista)
    }

    suspend fun eliminarProducto(producto: Producto) {
        productoDao.eliminarProducto(producto)
    }

    // Lógica Híbrida: Internet -> Base de Datos
    suspend fun inicializarDatosSiEsNecesario() {
        try {
            // 1. Intentamos descargar de Internet con tu nuevo link
            val productosInternet = RetrofitInstance.api.getProductos()

            if (productosInternet.isNotEmpty()) {
                // Si bajaron bien, guardamos en la base de datos (y la pantalla se actualiza sola)
                productoDao.insertarProductos(productosInternet)
                Log.d("REPO", "Datos descargados exitosamente: ${productosInternet.size}")
            }
        } catch (e: Exception) {
            // 2. Si falla internet, evitamos el círculo infinito
            Log.e("REPO", "Error de conexión: ${e.message}")

            // Si la base de datos está totalmente vacía, insertamos un respaldo
            // para que la app arranque y muestre algo.
            /* val respaldo = listOf(
                Producto("999", "Error de Red", 0.0, "Verifica tu conexión", "", "System", 0, 0)
            )
            productoDao.insertarProductos(respaldo)
            */
        }
    }
}