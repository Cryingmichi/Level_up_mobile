package com.example.level_up.ui.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.level_up.ui.login.AuthViewModel
import com.example.level_up.ui.theme.BlackBackground
import com.example.level_up.ui.theme.NeonGreen
import com.example.level_up.ui.theme.SurfaceDark
import com.example.level_up.ui.theme.TextGray
import com.example.level_up.ui.theme.TextWhite

@Composable
fun DrawerMenu(
    onNavigate: (String) -> Unit,
    onCloseDrawer: () -> Unit,
    authViewModel: AuthViewModel = viewModel(factory = AuthViewModel.Factory)
) {
    val usuario by authViewModel.usuarioActual.collectAsState()

    ModalDrawerSheet(
        drawerContainerColor = SurfaceDark,
        drawerContentColor = TextWhite
    ) {
        // --- CABECERA DEL MENÚ (PERFIL) ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(BlackBackground)
                .padding(24.dp)
        ) {
            // FOTO DE PERFIL (CÍRCULO)
            Box(
                contentAlignment = Alignment.Center
            ) {
                if (usuario?.fotoPerfilUri != null) {
                    // Si tiene foto guardada, la mostramos
                    AsyncImage(
                        model = usuario!!.fotoPerfilUri,
                        contentDescription = "Foto de perfil",
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .border(2.dp, NeonGreen, CircleShape),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    // Si no tiene foto, mostramos el icono por defecto
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(NeonGreen),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = Color.Black,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (usuario != null) {
                // --- USUARIO LOGUEADO ---
                Text(
                    text = "Hola, ${usuario!!.nombre}",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextWhite
                )
                Text(
                    text = usuario!!.email,
                    fontSize = 14.sp,
                    color = TextGray
                )
                Spacer(modifier = Modifier.height(8.dp))

                // Etiqueta de Rol
                AssistChip(
                    onClick = {},
                    label = { Text(usuario!!.rol.uppercase()) },
                    colors = AssistChipDefaults.assistChipColors(
                        labelColor = NeonGreen,
                        containerColor = Color.Transparent
                    ),
                    border = BorderStroke(1.dp, NeonGreen)
                )
            } else {
                // --- INVITADO ---
                Text(
                    text = "Bienvenido, Invitado",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextWhite
                )
                Text(
                    text = "Inicia sesión para ver tu perfil",
                    fontSize = 14.sp,
                    color = TextGray
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        onNavigate("login")
                        onCloseDrawer()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = NeonGreen)
                ) {
                    Text("Iniciar Sesión / Registrarse", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            }
        }

        HorizontalDivider(color = TextGray)

        // --- OPCIONES DE NAVEGACIÓN ---
        Column(modifier = Modifier.padding(12.dp)) {

            DrawerItem(icon = Icons.Default.Home, label = "Inicio") {
                onNavigate("home")
                onCloseDrawer()
            }

            DrawerItem(icon = Icons.Default.ShoppingCart, label = "Mi Carrito") {
                onNavigate("carrito")
                onCloseDrawer()
            }

            // Opciones solo para usuarios logueados
            if (usuario != null) {
                // AHORA SÍ: Navega a la pantalla de Editar Perfil
                DrawerItem(icon = Icons.Default.AccountCircle, label = "Mi Perfil") {
                    onNavigate("editar_perfil")
                    onCloseDrawer()
                }

                Spacer(modifier = Modifier.weight(1f))

                DrawerItem(icon = Icons.Default.ExitToApp, label = "Cerrar Sesión", color = Color.Red) {
                    authViewModel.logout()
                    onCloseDrawer()
                }
            }
        }
    }
}

@Composable
fun DrawerItem(
    icon: ImageVector,
    label: String,
    color: Color = TextWhite,
    onClick: () -> Unit
) {
    NavigationDrawerItem(
        label = { Text(text = label, color = color) },
        icon = { Icon(imageVector = icon, contentDescription = null, tint = if(color == Color.Red) Color.Red else NeonGreen) },
        selected = false,
        onClick = onClick,
        colors = NavigationDrawerItemDefaults.colors(
            unselectedContainerColor = Color.Transparent
        ),
        modifier = Modifier.padding(vertical = 4.dp)
    )
}