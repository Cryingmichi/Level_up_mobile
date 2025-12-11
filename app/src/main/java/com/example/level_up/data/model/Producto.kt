package com.example.level_up.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "productos")
data class Producto(
    @PrimaryKey
    @SerializedName("id") val id: String,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("precio") val precio: Double,
    @SerializedName("descripcion") val descripcion: String,
    @SerializedName("imagen") val imagen: String,
    @SerializedName("categoria") val categoria: String,
    @SerializedName("stock") val stock: Int,
    @SerializedName("stockCritico") val stockCritico: Int
)