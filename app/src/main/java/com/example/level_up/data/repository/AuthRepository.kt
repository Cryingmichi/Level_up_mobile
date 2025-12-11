package com.example.level_up.data.repository

import com.example.level_up.data.model.Usuario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthRepository {

    private val _usuarioActual = MutableStateFlow<Usuario?>(null)
    val usuarioActual: StateFlow<Usuario?> = _usuarioActual.asStateFlow()

    // Lista de usuarios en memoria
    private val usuariosRegistrados = mutableListOf(
        // 1. Admin
        Usuario("admin@duoc.cl", "Admin", "Sistema", "admin123", "admin", esDuoc = true, region = "Metropolitana", comuna = "Santiago"),
        // 2. Cliente
        Usuario("usuario@gmail.com", "Usuario", "Normal", "user123", "cliente", esDuoc = false, region = "Valparaíso", comuna = "Viña del Mar"),
        // 3. Vendedor (El que agregamos)
        Usuario("vendedor@duoc.cl", "Vendedor", "Oficial", "vendedor123", "admin", esDuoc = true, region = "Metropolitana", comuna = "Santiago")
    )

    fun iniciarSesion(email: String, clave: String): Boolean {
        val usuario = usuariosRegistrados.find { it.email == email && it.contrasena == clave }
        if (usuario != null) {
            _usuarioActual.value = usuario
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

    fun actualizarUsuarioActivo(usuario: Usuario) {
        val index = usuariosRegistrados.indexOfFirst { it.email == usuario.email }
        if (index != -1) usuariosRegistrados[index] = usuario
        _usuarioActual.value = usuario
    }

    fun cerrarSesion() { _usuarioActual.value = null }
}