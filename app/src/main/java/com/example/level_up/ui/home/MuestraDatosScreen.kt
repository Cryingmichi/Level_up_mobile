package com.example.level_up.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.ShoppingCart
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
import androidx.compose.ui.text.style.TextOverflow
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
fun MuestraDatosScreen(
    onOpenDrawer: () -> Unit,
    onProductoClick: (String) -> Unit,
    onAgregarClick: (Producto) -> Unit,
    viewModel: ProductoViewModel = viewModel(factory = ProductoViewModel.Factory)
) {
    val productos by viewModel.productosUiState.collectAsState()
    val categoriaActual by viewModel.categoriaSeleccionada.collectAsState()
    val categorias = listOf("Teclados", "Juegos de Mesa", "Accesorios", "Consolas", "Sillas Gamers")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Catálogo Gamer", fontWeight = FontWeight.Bold) },
                navigationIcon = { IconButton(onClick = onOpenDrawer) { Icon(Icons.Default.Menu, "Menú", tint = NeonGreen) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BlackBackground, titleContentColor = TextWhite, actionIconContentColor = NeonGreen)
            )
        },
        containerColor = BlackBackground
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            // Filtros
            LazyRow(
                contentPadding = PaddingValues(16.dp, 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = categoriaActual == null,
                        onClick = { viewModel.seleccionarCategoria(null) },
                        label = { Text("Todos") },
                        enabled = true,
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = NeonGreen, containerColor = SurfaceDark, labelColor = TextWhite),
                        border = FilterChipDefaults.filterChipBorder(borderColor = NeonGreen, enabled = true, selected = categoriaActual == null)
                    )
                }
                items(categorias) { cat ->
                    FilterChip(
                        selected = categoriaActual == cat,
                        onClick = { viewModel.seleccionarCategoria(cat) },
                        label = { Text(cat) },
                        enabled = true,
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = NeonGreen, containerColor = SurfaceDark, labelColor = TextWhite),
                        border = FilterChipDefaults.filterChipBorder(borderColor = NeonGreen, enabled = true, selected = categoriaActual == cat)
                    )
                }
            }

            // Grilla
            if (productos.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = NeonGreen)
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(productos) { producto ->
                        ProductCard(
                            producto = producto,
                            onClick = { onProductoClick(producto.id) },
                            onAgregar = { onAgregarClick(producto) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ProductCard(producto: Producto, onClick: () -> Unit, onAgregar: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = SurfaceDark),
        modifier = Modifier.fillMaxWidth().height(340.dp).clickable { onClick() }
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
            AsyncImage(
                model = producto.imagen, contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(140.dp).clip(RoundedCornerShape(8.dp)).background(Color.White),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(producto.categoria.uppercase(), color = TextGray, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            Text(producto.nombre, color = TextWhite, fontSize = 14.sp, fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)

            val precio = try { NumberFormat.getCurrencyInstance(Locale("es", "CL")).format(producto.precio) } catch (e: Exception) { "$${producto.precio}" }
            Text(precio, color = NeonGreen, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = onAgregar, colors = ButtonDefaults.buttonColors(containerColor = NeonGreen),
                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(4.dp), contentPadding = PaddingValues(0.dp)
            ) {
                Icon(Icons.Default.ShoppingCart, null, tint = Color.Black, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("Agregar", color = Color.Black, fontWeight = FontWeight.Bold)
            }
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text("Ver detalles", color = TextGray, fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))
            }
        }
    }
}