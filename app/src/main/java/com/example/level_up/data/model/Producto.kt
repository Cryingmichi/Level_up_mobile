package com.example.level_up.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "productos")
data class Producto(
    @PrimaryKey
    val id: String,
    val nombre: String,
    val precio: Double,
    val descripcion: String,
    val imagen: String,
    val categoria: String,
    val stock: Int,
    val stockCritico: Int
)