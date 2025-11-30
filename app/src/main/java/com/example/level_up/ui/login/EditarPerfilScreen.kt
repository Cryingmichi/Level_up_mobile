package com.example.level_up.ui.login

import android.Manifest
import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.level_up.ui.theme.*
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditarPerfilScreen(
    onBackClick: () -> Unit,
    viewModel: AuthViewModel = viewModel(factory = AuthViewModel.Factory)
) {
    val usuarioActual by viewModel.usuarioActual.collectAsState()
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    if (usuarioActual == null) {
        LaunchedEffect(Unit) { onBackClick() }
        return
    }

    // Datos editables
    var nombre by remember { mutableStateOf(usuarioActual!!.nombre) }
    var apellido by remember { mutableStateOf(usuarioActual!!.apellido) }
    var telefono by remember { mutableStateOf(usuarioActual!!.telefono) }
    var rut by remember { mutableStateOf(usuarioActual!!.rut) }
    var region by remember { mutableStateOf(usuarioActual!!.region) }
    var comuna by remember { mutableStateOf(usuarioActual!!.comuna) }
    var fechaNacimiento by remember { mutableStateOf(usuarioActual!!.fechaNacimiento) }

    // Foto
    var fotoUri by remember { mutableStateOf<String?>(usuarioActual!!.fotoPerfilUri) }
    var tempPhotoUri by remember { mutableStateOf<Uri?>(null) }

    // Seguridad (Cambio Contraseña)
    var passActual by remember { mutableStateOf("") }
    var passNueva by remember { mutableStateOf("") }
    var passConfirmar by remember { mutableStateOf("") }

    // --- PERMISOS Y CÁMARA ---
    val cameraLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success && tempPhotoUri != null) fotoUri = tempPhotoUri.toString()
    }

    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) {
            // Si da permiso, lanzamos la cámara
            val archivo = File(context.externalCacheDir, "foto_${System.currentTimeMillis()}.jpg")
            val uri = FileProvider.getUriForFile(context, "${context.packageName}.provider", archivo)
            tempPhotoUri = uri
            cameraLauncher.launch(uri)
        } else {
            Toast.makeText(context, "Se requiere permiso de cámara", Toast.LENGTH_SHORT).show()
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            val ruta = copiarImagenALocal(context, uri)
            if (ruta != null) fotoUri = ruta
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Editar Perfil", color = TextWhite) },
                navigationIcon = { IconButton(onClick = onBackClick) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = NeonGreen) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BlackBackground)
            )
        },
        containerColor = BlackBackground
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // --- FOTO ---
            Box(contentAlignment = Alignment.BottomEnd) {
                if (fotoUri != null) {
                    AsyncImage(
                        model = fotoUri,
                        contentDescription = null,
                        modifier = Modifier.size(140.dp).clip(CircleShape).border(2.dp, NeonGreen, CircleShape),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Box(modifier = Modifier.size(140.dp).clip(CircleShape).background(SurfaceDark).border(2.dp, NeonGreen, CircleShape), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Person, null, tint = TextGray, modifier = Modifier.size(70.dp))
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(
                    onClick = { permissionLauncher.launch(Manifest.permission.CAMERA) },
                    colors = ButtonDefaults.buttonColors(containerColor = SurfaceDark)
                ) {
                    Icon(Icons.Default.CameraAlt, null, tint = NeonGreen); Spacer(Modifier.width(8.dp)); Text("Cámara", color = TextWhite)
                }
                Button(
                    onClick = { galleryLauncher.launch("image/*") },
                    colors = ButtonDefaults.buttonColors(containerColor = SurfaceDark)
                ) {
                    Icon(Icons.Default.Image, null, tint = NeonGreen); Spacer(Modifier.width(8.dp)); Text("Galería", color = TextWhite)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- DATOS PERSONALES ---
            Text("Información Personal", color = NeonGreen, fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.Start))
            EditField("Nombre", nombre) { nombre = it }
            EditField("Apellido", apellido) { apellido = it }
            EditField("RUT", rut) { rut = it }
            EditField("Fecha Nacimiento", fechaNacimiento, KeyboardType.Number) { fechaNacimiento = it }
            EditField("Teléfono", telefono, KeyboardType.Phone) { telefono = it }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                EditField("Región", region, modifier = Modifier.weight(1f)) { region = it }
                EditField("Comuna", comuna, modifier = Modifier.weight(1f)) { comuna = it }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- CAMBIO DE CONTRASEÑA ---
            Card(colors = CardDefaults.cardColors(containerColor = SurfaceDark), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("Cambiar Contraseña", color = NeonGreen, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = passActual, onValueChange = { passActual = it },
                        label = { Text("Contraseña Actual") },
                        visualTransformation = PasswordVisualTransformation(),
                        colors = fieldColors(), modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = passNueva, onValueChange = { passNueva = it },
                        label = { Text("Nueva Contraseña") },
                        visualTransformation = PasswordVisualTransformation(),
                        colors = fieldColors(), modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = passConfirmar, onValueChange = { passConfirmar = it },
                        label = { Text("Confirmar Nueva") },
                        visualTransformation = PasswordVisualTransformation(),
                        colors = fieldColors(), modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // --- GUARDAR ---
            Button(
                onClick = {
                    // 1. Validar Contraseña si escribieron algo
                    if (passActual.isNotEmpty() || passNueva.isNotEmpty()) {
                        if (passNueva != passConfirmar) {
                            Toast.makeText(context, "Las nuevas contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                            return@Button
                        }
                        if (!viewModel.cambiarContrasena(passActual, passNueva)) {
                            Toast.makeText(context, "La contraseña actual es incorrecta", Toast.LENGTH_SHORT).show()
                            return@Button
                        }
                        Toast.makeText(context, "Contraseña actualizada", Toast.LENGTH_SHORT).show()
                    }

                    // 2. Guardar resto de datos
                    val usuarioEditado = usuarioActual!!.copy(
                        nombre = nombre, apellido = apellido, telefono = telefono,
                        rut = rut, region = region, comuna = comuna,
                        fechaNacimiento = fechaNacimiento, fotoPerfilUri = fotoUri
                    )
                    viewModel.guardarCambiosPerfil(usuarioEditado)
                    Toast.makeText(context, "Perfil guardado exitosamente", Toast.LENGTH_SHORT).show()
                    onBackClick()
                },
                colors = ButtonDefaults.buttonColors(containerColor = NeonGreen),
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("GUARDAR CAMBIOS", color = Color.Black, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// Función auxiliar para copiar imágenes (misma que tenías)
fun copiarImagenALocal(context: Context, uriOrigen: Uri): String? {
    return try {
        val inputStream: InputStream? = context.contentResolver.openInputStream(uriOrigen)
        val nombreArchivo = "perfil_${System.currentTimeMillis()}.jpg"
        val archivoDestino = File(context.filesDir, nombreArchivo)
        val outputStream = FileOutputStream(archivoDestino)
        inputStream?.copyTo(outputStream)
        inputStream?.close(); outputStream.close()
        archivoDestino.absolutePath
    } catch (e: Exception) { e.printStackTrace(); null }
}

@Composable
fun EditField(label: String, value: String, keyboardType: KeyboardType = KeyboardType.Text, modifier: Modifier = Modifier, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value, onValueChange = onValueChange, label = { Text(label) },
        colors = fieldColors(), keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        modifier = modifier.fillMaxWidth().padding(vertical = 4.dp)
    )
}