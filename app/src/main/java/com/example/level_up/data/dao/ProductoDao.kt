package com.example.level_up.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.level_up.data.model.Producto
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductoDao {

    // 1. OBTENER TODOS LOS PRODUCTOS
    // Retorna un "Flow", que es una lista viva. Si la base de datos cambia,
    // la pantalla se actualiza sola automáticamente.
    @Query("SELECT * FROM productos")
    fun obtenerProductos(): Flow<List<Producto>>

    // 2. OBTENER UN SOLO PRODUCTO (Para la pantalla de detalles)
    @Query("SELECT * FROM productos WHERE id = :id")
    suspend fun obtenerProductoPorId(id: String): Producto?

    // 3. OBTENER POR CATEGORÍA (Para filtrar en el home)
    @Query("SELECT * FROM productos WHERE categoria = :categoria")
    fun obtenerProductosPorCategoria(categoria: String): Flow<List<Producto>>

    // 4. GUARDAR O ACTUALIZAR LISTA DE PRODUCTOS
    // Si el producto ya existe (mismo ID), lo reemplaza con los datos nuevos.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarProductos(productos: List<Producto>)

    // 5. BORRAR TODO (Útil para limpiar la base de datos si es necesario)
    @Query("DELETE FROM productos")
    suspend fun borrarTodo()
}