package com.example.level_up.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "carrito")
data class CarritoItem(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val productoId: String,
    val nombre: String,
    val precio: Double,
    val imagen: String,
    val cantidad: Int,
    val stockMaximo: Int
)