package com.example.level_up.data.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.level_up.data.model.Resena
import kotlinx.coroutines.flow.Flow

@Dao
interface ResenaDao {
    @Query("SELECT * FROM resenas WHERE productoId = :prodId")
    fun obtenerResenasPorProducto(prodId: String): Flow<List<Resena>>

    @Insert
    suspend fun insertarResena(resena: Resena)
}