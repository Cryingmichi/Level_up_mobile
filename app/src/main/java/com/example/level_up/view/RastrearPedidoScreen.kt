package com.example.level_up.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.level_up.ui.theme.BlackBackground
import com.example.level_up.ui.theme.NeonBlue
import com.example.level_up.ui.theme.NeonGreen
import com.example.level_up.ui.theme.SurfaceDark
import com.example.level_up.ui.theme.TextGray
import com.example.level_up.ui.theme.TextWhite

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RastrearPedidoScreen(
    onVolverInicio: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Seguimiento de Pedido", color = TextWhite) },
                navigationIcon = {
                    IconButton(onClick = onVolverInicio) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = NeonGreen)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BlackBackground)
            )
        },
        containerColor = BlackBackground
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // 1. MENSAJE DE ÉXITO
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                tint = BlackBackground,
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(NeonGreen)
                    .padding(16.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text("¡Compra Exitosa!", color = NeonGreen, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("Tu pedido #LU-8842 está en proceso", color = TextGray)

            Spacer(modifier = Modifier.height(32.dp))

            // 2. MAPA SIMULADO
            Card(
                colors = CardDefaults.cardColors(containerColor = SurfaceDark),
                modifier = Modifier.fillMaxWidth().height(200.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    // Aquí iría el mapa real (Google Maps), por ahora simulamos con un icono
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = NeonBlue,
                        modifier = Modifier.size(64.dp)
                    )
                    Text("Mapa de Envío en Tiempo Real", color = TextWhite, modifier = Modifier.padding(top = 80.dp))
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // 3. ESTADOS DEL PEDIDO
            Text("Estado del Envío", color = TextWhite, fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.Start))
            Spacer(modifier = Modifier.height(16.dp))

            EstadoItem("Pedido Confirmado", "Hemos recibido tu orden", true)
            EstadoLinea(true)
            EstadoItem("Preparando", "Estamos empaquetando tus productos", true)
            EstadoLinea(true)
            EstadoItem("En Camino", "El repartidor va hacia tu domicilio", false)
            EstadoLinea(false)
            EstadoItem("Entregado", "Disfruta tu compra", false)

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onVolverInicio,
                colors = ButtonDefaults.buttonColors(containerColor = NeonGreen),
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("VOLVER AL INICIO", color = Color.Black, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun EstadoItem(titulo: String, desc: String, activo: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .background(if (activo) NeonGreen else TextGray),
            contentAlignment = Alignment.Center
        ) {
            if (activo) Icon(Icons.Default.Check, null, tint = Color.Black, modifier = Modifier.size(16.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(titulo, color = if (activo) TextWhite else TextGray, fontWeight = FontWeight.Bold)
            Text(desc, color = TextGray, fontSize = 12.sp)
        }
    }
}

@Composable
fun EstadoLinea(activo: Boolean) {
    Box(
        modifier = Modifier
            .padding(start = 11.dp) // Centrado con el círculo
            .width(2.dp)
            .height(24.dp)
            .background(if (activo) NeonGreen else TextGray)
    )
}