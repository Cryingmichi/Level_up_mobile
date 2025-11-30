package com.example.level_up.navigation

import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.level_up.ui.cart.CarritoScreen
import com.example.level_up.ui.home.MuestraDatosScreen
import com.example.level_up.ui.login.EditarPerfilScreen
import com.example.level_up.ui.login.LoginScreen
import com.example.level_up.ui.view.DrawerMenu
import com.example.level_up.viewmodel.CarritoViewModel
import kotlinx.coroutines.launch

@Composable
fun AppNav() {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    // --- INSTANCIA DEL CARRITO COMPARTIDA ---
    // Al crearla aquí, vive mientras la app esté abierta y se comparte entre pantallas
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

                // 1. HOME
                composable("home") {
                    MuestraDatosScreen(
                        onOpenDrawer = { scope.launch { drawerState.open() } },
                        onAgregarClick = { producto ->
                            carritoViewModel.agregarProducto(producto)
                            Toast.makeText(context, "Agregado: ${producto.nombre}", Toast.LENGTH_SHORT).show()
                        },
                        // --- AQUÍ CONECTAMOS EL CLIC ---
                        onProductoClick = { productoId ->
                            navController.navigate("detalle/$productoId")
                        }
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
                        onComprarClick = {
                            // --- CAMBIO AQUÍ: NAVEGAR AL RASTREO ---
                            navController.navigate("rastreo") {
                                // Borramos el historial para que al volver atrás no vuelva al carrito
                                popUpTo("home")
                            }
                        }
                    )
                }

                // 4. EDITAR PERFIL
                composable("editar_perfil") {
                    EditarPerfilScreen(onBackClick = { navController.popBackStack() })
                }

                composable("rastreo") {
                    // Importamos la pantalla que acabas de crear
                    com.example.level_up.ui.view.RastrearPedidoScreen(
                        onVolverInicio = {
                            navController.navigate("home") {
                                popUpTo("home") { inclusive = true }
                            }
                        }
                    )
                }

                composable("detalle/{productoId}") { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("productoId") ?: ""
                    com.example.level_up.ui.detail.DetalleProductoScreen(
                        productoId = id,
                        onBackClick = { navController.popBackStack() },
                        onAgregarClick = { producto ->
                            carritoViewModel.agregarProducto(producto)
                            Toast.makeText(context, "Agregado al carrito", Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }
        }
    }
}