package com.example.level_up.data.repository

import com.example.level_up.data.model.Usuario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthRepository {

    // Aquí guardamos quién está conectado. Si es null, es "Invitado".
    private val _usuarioActual = MutableStateFlow<Usuario?>(null)
    val usuarioActual: StateFlow<Usuario?> = _usuarioActual.asStateFlow()

    // Base de datos simulada en memoria
    private val usuariosRegistrados = mutableListOf(
        Usuario(
            email = "admin@duoc.cl",
            nombre = "Admin",
            apellido = "Sistema",
            contrasena = "admin123",
            rol = "admin",
            esDuoc = true,
            region = "Metropolitana",
            comuna = "Santiago"
        ),
        Usuario(
            email = "usuario@gmail.com",
            nombre = "Usuario",
            apellido = "Normal",
            contrasena = "user123",
            rol = "cliente",
            esDuoc = false,
            region = "Valparaíso",
            comuna = "Viña del Mar"
        )
    )

    fun iniciarSesion(email: String, clave: String): Boolean {
        val usuarioEncontrado = usuariosRegistrados.find {
            it.email == email && it.contrasena == clave
        }
        if (usuarioEncontrado != null) {
            _usuarioActual.value = usuarioEncontrado
            return true
        }
        return false
    }

    fun registrarUsuario(usuario: Usuario): Boolean {
        if (usuariosRegistrados.any { it.email == usuario.email }) return false
        usuariosRegistrados.add(usuario)
        _usuarioActual.value = usuario
        return true
    }

    // --- ESTA ES LA FUNCIÓN QUE TE FALTABA ---
    fun actualizarUsuarioActivo(usuario: Usuario) {
        // 1. Buscamos al usuario en la lista por su email
        val index = usuariosRegistrados.indexOfFirst { it.email == usuario.email }

        if (index != -1) {
            // 2. Lo reemplazamos en la "base de datos" (lista)
            usuariosRegistrados[index] = usuario
        }

        // 3. Actualizamos el estado actual para que la UI se entere del cambio
        _usuarioActual.value = usuario
    }
    // -----------------------------------------

    fun cerrarSesion() {
        _usuarioActual.value = null
    }
}