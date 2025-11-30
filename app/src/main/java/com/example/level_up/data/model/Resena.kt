package com.example.level_up.data.model
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "resenas")
data class Resena(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val productoId: String,
    val usuarioNombre: String,
    val comentario: String,
    val puntuacion: Int // 1 a 5 estrellas
)