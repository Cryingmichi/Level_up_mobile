package com.example.level_up.ui.cart

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.level_up.data.model.Producto
import com.example.level_up.ui.theme.BlackBackground
import com.example.level_up.ui.theme.NeonGreen
import com.example.level_up.ui.theme.SurfaceDark
import com.example.level_up.ui.theme.TextGray
import com.example.level_up.ui.theme.TextWhite
import com.example.level_up.viewmodel.CarritoViewModel
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarritoScreen(
    viewModel: CarritoViewModel,
    onBackClick: () -> Unit,
    onComprarClick: () -> Unit // Para ir al "Rastreador" o Checkout
) {
    val items by viewModel.itemsCarrito.collectAsState()
    val total = viewModel.totalPagar

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Carrito", color = TextWhite) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, null, tint = NeonGreen)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BlackBackground)
            )
        },
        containerColor = BlackBackground,
        bottomBar = {
            if (items.isNotEmpty()) {
                ResumenCompra(total = total, onComprar = {
                    viewModel.vaciarCarrito() // Simulamos la compra vaciando
                    onComprarClick()
                })
            }
        }
    ) { padding ->
        if (items.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("El carrito está vacío", color = TextGray)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(items.toList()) { (producto, cantidad) ->
                    ItemCarrito(producto, cantidad, viewModel)
                }
            }
        }
    }
}

@Composable
fun ItemCarrito(producto: Producto, cantidad: Int, viewModel: CarritoViewModel) {
    Card(
        colors = CardDefaults.cardColors(containerColor = SurfaceDark),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = producto.imagen,
                contentDescription = null,
                modifier = Modifier.size(80.dp).clip(RoundedCornerShape(8.dp)).background(Color.White),
                contentScale = ContentScale.Fit
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(producto.nombre, color = TextWhite, fontWeight = FontWeight.Bold)
                val precioUnitario = NumberFormat.getCurrencyInstance(Locale("es", "CL")).format(producto.precio)
                Text(precioUnitario, color = NeonGreen)
            }
            // Controles de Cantidad
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { viewModel.quitarProducto(producto) }) {
                    Icon(Icons.Default.Remove, null, tint = TextGray)
                }
                Text("$cantidad", color = TextWhite)
                IconButton(onClick = { viewModel.agregarProducto(producto) }) {
                    Icon(Icons.Default.Add, null, tint = NeonGreen)
                }
            }
        }
    }
}

@Composable
fun ResumenCompra(total: Double, onComprar: () -> Unit) {
    val formatoMoneda = NumberFormat.getCurrencyInstance(Locale("es", "CL")).format(total)

    Column(
        modifier = Modifier.background(SurfaceDark).padding(16.dp)
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Total:", color = TextWhite, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text(formatoMoneda, color = NeonGreen, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = onComprar,
            colors = ButtonDefaults.buttonColors(containerColor = NeonGreen),
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("IR A PAGAR", color = Color.Black, fontWeight = FontWeight.Bold)
        }
    }
}