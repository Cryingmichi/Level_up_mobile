package com.example.level_up.ui.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.level_up.data.model.Producto
import com.example.level_up.ui.theme.*
import com.example.level_up.viewmodel.ProductoViewModel
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleProductoScreen(
    productoId: String,
    onBackClick: () -> Unit,
    onAgregarClick: (Producto) -> Unit,
    viewModel: ProductoViewModel = viewModel(factory = ProductoViewModel.Factory)
) {
    var producto by remember { mutableStateOf<Producto?>(null) }

    // Cargar producto al iniciar
    LaunchedEffect(productoId) {
        producto = viewModel.obtenerProductoPorId(productoId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(producto?.nombre ?: "Detalle", color = TextWhite, maxLines = 1) },
                navigationIcon = { IconButton(onClick = onBackClick) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = NeonGreen) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BlackBackground)
            )
        },
        containerColor = BlackBackground,
        bottomBar = {
            // BOTÓN AGREGAR FIJO ABAJO
            if (producto != null) {
                Button(
                    onClick = { onAgregarClick(producto!!) },
                    colors = ButtonDefaults.buttonColors(containerColor = NeonGreen),
                    modifier = Modifier.fillMaxWidth().padding(16.dp).height(50.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Agregar al carrito", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
            }
        }
    ) { padding ->
        if (producto == null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = NeonGreen) }
        } else {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                // 1. IMAGEN
                AsyncImage(
                    model = producto!!.imagen, contentDescription = null,
                    modifier = Modifier.fillMaxWidth().height(250.dp).clip(RoundedCornerShape(12.dp)).background(Color.White),
                    contentScale = ContentScale.Fit
                )
                Spacer(Modifier.height(16.dp))

                // 2. TÍTULO Y PRECIO
                Text(producto!!.nombre, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = TextWhite)
                Text(producto!!.categoria, fontSize = 14.sp, color = TextGray)

                val precio = try { NumberFormat.getCurrencyInstance(Locale("es", "CL")).format(producto!!.precio) } catch (e: Exception) { "$${producto!!.precio}" }
                Text(precio, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = NeonGreen, modifier = Modifier.padding(vertical = 8.dp))

                Divider(color = SurfaceDark, thickness = 1.dp)
                Spacer(Modifier.height(16.dp))

                // 3. DESCRIPCIÓN
                Text("Descripción", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = TextWhite)
                Text(producto!!.descripcion, color = TextGray, modifier = Modifier.padding(top = 4.dp))

                Spacer(Modifier.height(24.dp))

                // 4. ESPECIFICACIONES (Tabla simulada)
                Text("Especificaciones", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = TextWhite)
                Spacer(Modifier.height(8.dp))
                Card(colors = CardDefaults.cardColors(containerColor = SurfaceDark)) {
                    Column(Modifier.padding(12.dp)) {
                        SpecRow("ID Producto", producto!!.id)
                        SpecRow("Categoría", producto!!.categoria)
                        SpecRow("Stock Disponible", "${producto!!.stock} unidades")
                        SpecRow("Garantía", "6 Meses") // Dato simulado
                    }
                }

                Spacer(Modifier.height(32.dp))

                // 5. RESEÑAS (Simulado visualmente como tu foto)
                Text("Reseñas", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = TextWhite)
                Spacer(Modifier.height(8.dp))

                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF121212)), // Fondo negro casi puro
                    border = androidx.compose.foundation.BorderStroke(1.dp, SurfaceDark),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Escribe tu reseña", color = TextWhite, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))

                        // Caja falsa de input (Visual)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .background(SurfaceDark, RoundedCornerShape(4.dp))
                                .padding(12.dp),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            Text("Debes iniciar sesión", color = TextGray, fontSize = 14.sp)
                        }

                        Spacer(Modifier.height(12.dp))

                        // Estrellas
                        Row {
                            repeat(5) { Icon(Icons.Default.Star, null, tint = Color(0xFFFFD700), modifier = Modifier.size(20.dp)) }
                        }

                        Spacer(Modifier.height(12.dp))

                        Button(
                            onClick = { },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)), // Verde oscuro
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text("Enviar reseña", color = TextWhite)
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))
                Text("Reseñas de otros usuarios", color = TextWhite, fontWeight = FontWeight.Bold)
                Text("(0 reseñas) No hay reseñas todavía.", color = TextGray, fontSize = 14.sp)

                Spacer(Modifier.height(80.dp)) // Espacio para el botón flotante
            }
        }
    }
}

@Composable
fun SpecRow(clave: String, valor: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(clave, color = TextGray, fontWeight = FontWeight.Medium)
        Text(valor, color = TextWhite, fontWeight = FontWeight.Bold)
    }
    Divider(color = BlackBackground, thickness = 1.dp)
}