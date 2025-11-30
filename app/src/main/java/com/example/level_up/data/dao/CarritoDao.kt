package com.example.level_up.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.level_up.data.model.CarritoItem
import kotlinx.coroutines.flow.Flow

@Dao
interface CarritoDao {
    // Ver todo el carrito
    @Query("SELECT * FROM carrito")
    fun obtenerCarrito(): Flow<List<CarritoItem>>

    // Buscar si un producto ya está en el carrito (para sumar cantidad en vez de duplicar)
    @Query("SELECT * FROM carrito WHERE productoId = :prodId LIMIT 1")
    suspend fun buscarProductoEnCarrito(prodId: String): CarritoItem?

    // Guardar (Insertar o Reemplazar)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(item: CarritoItem)

    // Borrar un item específico
    @Query("DELETE FROM carrito WHERE id = :id")
    suspend fun eliminar(id: Int)

    // Vaciar carrito (Checkout)
    @Query("DELETE FROM carrito")
    suspend fun vaciarCarrito()
}