package com.example.level_up.viewmodel

import androidx.lifecycle.ViewModel
import com.example.level_up.data.model.Producto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CarritoViewModel : ViewModel() {

    // Mapa de Producto -> Cantidad (Ej: {Teclado=1, Mouse=2})
    private val _itemsCarrito = MutableStateFlow<Map<Producto, Int>>(emptyMap())
    val itemsCarrito: StateFlow<Map<Producto, Int>> = _itemsCarrito.asStateFlow()

    // Calcular total a pagar
    val totalPagar: Double
        get() = _itemsCarrito.value.entries.sumOf { (producto, cantidad) -> producto.precio * cantidad }

    fun agregarProducto(producto: Producto) {
        _itemsCarrito.update { items ->
            val cantidadActual = items[producto] ?: 0
            // Creamos un nuevo mapa con la cantidad actualizada
            items + (producto to (cantidadActual + 1))
        }
    }

    fun quitarProducto(producto: Producto) {
        _itemsCarrito.update { items ->
            val cantidadActual = items[producto] ?: 0
            if (cantidadActual > 1) {
                items + (producto to (cantidadActual - 1))
            } else {
                items - producto // Si queda 0, lo borramos del mapa
            }
        }
    }

    fun eliminarProductoTotalmente(producto: Producto) {
        _itemsCarrito.update { items -> items - producto }
    }

    fun vaciarCarrito() {
        _itemsCarrito.value = emptyMap()
    }
}