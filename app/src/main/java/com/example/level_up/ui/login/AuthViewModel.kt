package com.example.level_up.ui.login

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.level_up.data.model.Usuario
import com.example.level_up.data.repository.AuthRepository
import kotlinx.coroutines.flow.StateFlow

class AuthViewModel(
    private val authRepository: AuthRepository,
    private val context: Context
) : ViewModel() {

    val usuarioActual: StateFlow<Usuario?> = authRepository.usuarioActual

    init {
        verificarSesionGuardada()
    }

    private fun verificarSesionGuardada() {
        val sharedPref = context.getSharedPreferences("LevelUpPrefs", Context.MODE_PRIVATE)
        val email = sharedPref.getString("email_usuario", null)
        val clave = sharedPref.getString("clave_usuario", null)
        if (email != null && clave != null) {
            authRepository.iniciarSesion(email, clave)
        }
    }

    fun login(email: String, clave: String): Boolean {
        val exito = authRepository.iniciarSesion(email, clave)
        if (exito) guardarSesion(email, clave)
        return exito
    }

    fun registro(usuario: Usuario): Boolean {
        val exito = authRepository.registrarUsuario(usuario)
        if (exito) guardarSesion(usuario.email, usuario.contrasena)
        return exito
    }

    // --- NUEVA FUNCIÓN PARA GUARDAR CAMBIOS DE PERFIL ---
    fun guardarCambiosPerfil(usuarioEditado: Usuario) {
        // 1. Actualizamos el usuario en el repositorio (Memoria)
        authRepository.actualizarUsuarioActivo(usuarioEditado)

        // 2. Actualizamos la sesión en disco (por si cambió la contraseña)
        guardarSesion(usuarioEditado.email, usuarioEditado.contrasena)
    }

    fun cambiarContrasena(antigua: String, nueva: String): Boolean {
        val actual = usuarioActual.value
        if (actual != null && actual.contrasena == antigua) {
            return true
        }
        return false
    }

    fun logout() {
        authRepository.cerrarSesion()
        val sharedPref = context.getSharedPreferences("LevelUpPrefs", Context.MODE_PRIVATE)
        sharedPref.edit().clear().apply()
    }

    private fun guardarSesion(email: String, clave: String) {
        val sharedPref = context.getSharedPreferences("LevelUpPrefs", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putString("email_usuario", email)
            putString("clave_usuario", clave)
            apply()
        }
    }

    companion object {
        // Usamos una instancia única del repositorio para mantener los datos en memoria mientras la app vive
        private val repository = AuthRepository()

        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as android.app.Application
                AuthViewModel(repository, app.applicationContext)
            }
        }
    }
}