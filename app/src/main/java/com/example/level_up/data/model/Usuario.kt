package com.example.level_up.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuarios")
data class Usuario(
    @PrimaryKey
    val email: String,
    val nombre: String,
    val apellido: String,
    val contrasena: String,
    val rol: String,         // "admin" o "cliente"
    val region: String = "",
    val comuna: String = "",
    val telefono: String = "",
    val rut: String = "",
    val esDuoc: Boolean = false,
    val fotoPerfilUri: String? = null,
    val fechaNacimiento: String = ""
)