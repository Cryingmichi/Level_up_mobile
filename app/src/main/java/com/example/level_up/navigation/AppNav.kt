package com.example.level_up.navigation

import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.level_up.ui.cart.CarritoScreen
import com.example.level_up.ui.detail.DetalleProductoScreen
import com.example.level_up.ui.home.MuestraDatosScreen
import com.example.level_up.ui.login.EditarPerfilScreen
import com.example.level_up.ui.login.LoginScreen
import com.example.level_up.ui.view.DrawerMenu
import com.example.level_up.ui.view.RastrearPedidoScreen
import com.example.level_up.viewmodel.CarritoViewModel
import kotlinx.coroutines.launch

@Composable
fun AppNav() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val carritoViewModel: CarritoViewModel = viewModel()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            DrawerMenu(
                onNavigate = { ruta ->
                    navController.navigate(ruta)
                    scope.launch { drawerState.close() }
                },
                onCloseDrawer = { scope.launch { drawerState.close() } }
            )
        }
    ) {
        Scaffold { paddingValues ->
            NavHost(
                navController = navController,
                startDestination = "home",
                modifier = Modifier.padding(paddingValues)
            ) {
                // 1. HOME (ESTABLE - Sin onEditarClick)
                composable("home") {
                    MuestraDatosScreen(
                        onOpenDrawer = { scope.launch { drawerState.open() } },
                        onProductoClick = { id -> navController.navigate("detalle/$id") },
                        onAgregarClick = { prod ->
                            carritoViewModel.agregarProducto(prod)
                            Toast.makeText(context, "Agregado al carrito", Toast.LENGTH_SHORT).show()
                        }
                        // Quitamos onEditarClick para que no haya error
                    )
                }

                // 2. LOGIN
                composable("login") {
                    LoginScreen(
                        onLoginSuccess = {
                            navController.navigate("home") { popUpTo("home") { inclusive = true } }
                            scope.launch { drawerState.close() }
                        },
                        onBackClick = { navController.popBackStack() }
                    )
                }

                // 3. CARRITO
                composable("carrito") {
                    CarritoScreen(
                        viewModel = carritoViewModel,
                        onBackClick = { navController.popBackStack() },
                        onComprarClick = { navController.navigate("rastreo") }
                    )
                }

                // 4. DETALLE
                composable("detalle/{productoId}") { entry ->
                    val id = entry.arguments?.getString("productoId") ?: ""
                    DetalleProductoScreen(
                        productoId = id,
                        onBackClick = { navController.popBackStack() },
                        onAgregarClick = { prod -> carritoViewModel.agregarProducto(prod) }
                    )
                }

                // 5. EDITAR PERFIL
                composable("editar_perfil") {
                    EditarPerfilScreen(onBackClick = { navController.popBackStack() })
                }

                // 6. RASTREO
                composable("rastreo") {
                    RastrearPedidoScreen(
                        onVolverInicio = { navController.navigate("home") { popUpTo("home") { inclusive = true } } }
                    )
                }

                // 7. ADMINISTRACIÓN DE PRODUCTOS (BORRAMOS TODAS LAS RUTAS ADMIN)
                // Se eliminaron las rutas admin_producto y admin_producto/{id}
            }
        }
    }
}