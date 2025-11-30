package com.example.level_up.ui.login

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.level_up.data.model.Usuario
import com.example.level_up.ui.theme.*

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onBackClick: () -> Unit,
    // CORRECCIÓN: Usamos AuthViewModel, que es el que creamos anteriormente
    viewModel: AuthViewModel = viewModel(factory = AuthViewModel.Factory)
) {
    // Estados campos
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // Registro
    var nombre by remember { mutableStateOf("") }
    var apellido by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var region by remember { mutableStateOf("") }
    var comuna by remember { mutableStateOf("") }
    var fechaNacimiento by remember { mutableStateOf("") }
    var rut by remember { mutableStateOf("") }

    var isRegistering by remember { mutableStateOf(false) }
    var passwordVisible by remember { mutableStateOf(false) }

    // Estado local para errores
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BlackBackground),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(16.dp)
                .heightIn(max = 700.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceDark),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .verticalScroll(scrollState),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = if (isRegistering) "Crear Cuenta" else "Bienvenido",
                    fontSize = 28.sp, fontWeight = FontWeight.Bold, color = TextWhite
                )

                if (isRegistering) {
                    OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") }, colors = fieldColors(), modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = apellido, onValueChange = { apellido = it }, label = { Text("Apellido") }, colors = fieldColors(), modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = rut, onValueChange = { rut = it }, label = { Text("RUT") }, colors = fieldColors(), modifier = Modifier.fillMaxWidth())

                    // --- FECHA CON FORMATO AUTOMÁTICO ---
                    OutlinedTextField(
                        value = fechaNacimiento,
                        onValueChange = { input ->
                            if (input.length <= 10) {
                                var formated = input.filter { it.isDigit() }
                                if (formated.length >= 2) formated = formated.substring(0, 2) + "-" + formated.substring(2)
                                if (formated.length >= 5) formated = formated.substring(0, 5) + "-" + formated.substring(5)
                                if (formated.length > 10) formated = formated.substring(0, 10)
                                fechaNacimiento = formated
                            }
                        },
                        label = { Text("Fecha Nacimiento (DD-MM-AAAA)") },
                        colors = fieldColors(),
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        placeholder = { Text("01-01-2000", color = TextGray) }
                    )

                    OutlinedTextField(value = telefono, onValueChange = { telefono = it }, label = { Text("Teléfono") }, colors = fieldColors(), modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(value = region, onValueChange = { region = it }, label = { Text("Región") }, colors = fieldColors(), modifier = Modifier.weight(1f))
                        OutlinedTextField(value = comuna, onValueChange = { comuna = it }, label = { Text("Comuna") }, colors = fieldColors(), modifier = Modifier.weight(1f))
                    }
                }

                // EMAIL
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Correo Electrónico") },
                    colors = fieldColors(),
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                )

                // CONTRASEÑA
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Contraseña") },
                    colors = fieldColors(),
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        val image = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(imageVector = image, contentDescription = null, tint = TextGray)
                        }
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
                )

                // Mensaje de error local
                if (errorMessage != null) {
                    Text(text = errorMessage!!, color = Color.Red, fontSize = 14.sp)
                }

                Button(
                    onClick = {
                        errorMessage = null // Limpiar error previo
                        if (isRegistering) {
                            if (email.isBlank() || password.isBlank() || nombre.isBlank()) {
                                errorMessage = "Por favor completa los campos obligatorios"
                            } else {
                                val esDuoc = email.contains("@duoc.cl")
                                val nuevoUsuario = Usuario(
                                    email = email, nombre = nombre, apellido = apellido,
                                    contrasena = password, rol = "cliente", esDuoc = esDuoc,
                                    rut = rut, telefono = telefono, region = region, comuna = comuna,
                                    fechaNacimiento = fechaNacimiento
                                )
                                if (viewModel.registro(nuevoUsuario)) {
                                    onLoginSuccess()
                                } else {
                                    errorMessage = "El correo ya está registrado"
                                }
                            }
                        } else {
                            if (viewModel.login(email, password)) {
                                onLoginSuccess()
                            } else {
                                errorMessage = "Credenciales incorrectas"
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = NeonGreen),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(if (isRegistering) "Registrarse" else "Iniciar Sesión", color = Color.Black, fontWeight = FontWeight.Bold)
                }

                Text(
                    text = if (isRegistering) "¿Ya tienes cuenta? Inicia Sesión" else "¿No tienes cuenta? Regístrate",
                    color = NeonGreen,
                    modifier = Modifier.clickable {
                        isRegistering = !isRegistering
                        errorMessage = null
                    }
                )
            }
        }
    }
}

// Reutilizamos la configuración de colores
@Composable
fun fieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = NeonGreen,
    unfocusedBorderColor = TextGray,
    focusedLabelColor = NeonGreen,
    unfocusedLabelColor = TextGray,
    focusedTextColor = TextWhite,
    unfocusedTextColor = TextWhite,
    cursorColor = NeonGreen
)