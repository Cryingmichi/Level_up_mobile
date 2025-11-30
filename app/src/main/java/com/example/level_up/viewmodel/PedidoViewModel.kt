package com.example.level_up.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Modelo de datos para cada paso del rastreo
data class EstadoPedido(
    val titulo: String,
    val fecha: String,
    val completado: Boolean
)

class PedidoViewModel : ViewModel() {

    // Lista de estados que la pantalla va a "observar"
    private val _estadosPedido = MutableStateFlow<List<EstadoPedido>>(emptyList())
    val estadosPedido: StateFlow<List<EstadoPedido>> = _estadosPedido.asStateFlow()

    // Para saber si hay un pedido activo o no
    private val _pedidoActivo = MutableStateFlow(false)
    val pedidoActivo: StateFlow<Boolean> = _pedidoActivo.asStateFlow()

    fun iniciarSimulacionPedido() {
        _pedidoActivo.value = true

        // 1. Definimos los pasos del envío
        val pasosTitulos = listOf(
            "Pedido confirmado y preparado",
            "Salido del centro logístico",
            "Llegó a la oficina de transporte",
            "En reparto",
            "Pedido Entregado"
        )

        // 2. Inicializamos la lista: Todos "Falso" (desmarcados) y sin fecha
        // Usamos reversed() al mostrar, pero aquí los manejamos en orden lógico (1 al 5)
        var listaActual = pasosTitulos.map { titulo ->
            EstadoPedido(titulo, "Pendiente...", false)
        }.toMutableList()

        _estadosPedido.value = listaActual

        // 3. Iniciamos la cuenta regresiva en segundo plano (Corrutina)
        viewModelScope.launch {
            for (i in listaActual.indices) {
                // Esperar 10 segundos
                delay(10000)

                // Actualizar el paso actual a "Completado" con la hora actual
                val pasoCompletado = listaActual[i].copy(
                    completado = true,
                    fecha = obtenerHoraActual()
                )
                listaActual[i] = pasoCompletado

                // Avisar a la pantalla que hubo un cambio
                _estadosPedido.value = listaActual.toList()
            }
        }
    }

    // Función auxiliar para sacar la hora bonita
    private fun obtenerHoraActual(): String {
        return SimpleDateFormat("dd MMM, HH:mm:ss", Locale.getDefault()).format(Date())
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                PedidoViewModel()
            }
        }
    }
}