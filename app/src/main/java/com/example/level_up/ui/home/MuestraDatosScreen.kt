package com.example.level_up.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items // <--- IMPORTANTE PARA EL FILTRO
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items // <--- IMPORTANTE PARA LA GRILLA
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
                navigationIcon = {
                    IconButton(onClick = onOpenDrawer) {
                        Icon(Icons.Default.Menu, contentDescription = "Menú", tint = NeonGreen)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BlackBackground,
                    titleContentColor = TextWhite,
                    actionIconContentColor = NeonGreen
                )
            )
        },
        containerColor = BlackBackground
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {

            // --- BARRA DE FILTROS ---
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // CHIP "TODOS"
                item {
                    FilterChip(
                        selected = categoriaActual == null,
                        onClick = { viewModel.seleccionarCategoria(null) },
                        label = { Text("Todos") },
                        enabled = true,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = NeonGreen,
                            selectedLabelColor = Color.Black,
                            containerColor = SurfaceDark,
                            labelColor = TextWhite
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            borderColor = NeonGreen,
                            enabled = true,
                            selected = categoriaActual == null
                        )
                    )
                }

                // CHIPS DE CATEGORÍAS (AQUÍ ESTABA EL ERROR)
                items(categorias) { cat -> // <--- CORREGIDO: Se quita "count ="
                    FilterChip(
                        selected = categoriaActual == cat,
                        onClick = { viewModel.seleccionarCategoria(cat) },
                        label = { Text(cat) },
                        enabled = true,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = NeonGreen,
                            selectedLabelColor = Color.Black,
                            containerColor = SurfaceDark,
                            labelColor = TextWhite
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            borderColor = NeonGreen,
                            enabled = true,
                            selected = categoriaActual == cat
                        )
                    )
                }
            }

            // --- GRILLA DE PRODUCTOS ---
            if (productos.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No hay productos aquí", color = TextGray)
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
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(320.dp)
            .clickable { onClick() } // Hace clicable toda la tarjeta
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
            AsyncImage(
                model = producto.imagen, contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.White),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text(text = producto.categoria.uppercase(), color = TextGray, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            Text(text = producto.nombre, color = TextWhite, fontSize = 14.sp, fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis, modifier = Modifier.height(40.dp))

            val precio = try { NumberFormat.getCurrencyInstance(Locale("es", "CL")).format(producto.precio) } catch (e: Exception) { "$${producto.precio}" }
            Text(text = precio, color = NeonGreen, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)

            Spacer(modifier = Modifier.weight(1f))

            // Botón Agregar
            Button(
                onClick = onAgregar,
                colors = ButtonDefaults.buttonColors(containerColor = NeonGreen),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(4.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Icon(Icons.Default.ShoppingCart, null, tint = Color.Black, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("Agregar", color = Color.Black, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }

            // Texto Ver detalles
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Text(text = "Ver detalles", color = TextGray, fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))
            }
        }
    }
}