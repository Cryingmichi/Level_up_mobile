package com.example.level_up.data.repository

import com.example.level_up.data.dao.CarritoDao
import com.example.level_up.data.model.CarritoItem
import com.example.level_up.data.model.Producto
import kotlinx.coroutines.flow.Flow

class CarritoRepository(private val carritoDao: CarritoDao) {

    val itemsCarrito: Flow<List<CarritoItem>> = carritoDao.obtenerCarrito()

    // Agregar producto desde el catálogo
    suspend fun agregarProducto(producto: Producto) {
        val itemExistente = carritoDao.buscarProductoEnCarrito(producto.id)

        if (itemExistente != null) {
            // Si ya existe, solo sumamos si no supera el stock
            if (itemExistente.cantidad < itemExistente.stockMaximo) {
                val itemActualizado = itemExistente.copy(cantidad = itemExistente.cantidad + 1)
                carritoDao.insertar(itemActualizado)
            }
        } else {
            // Si no existe, lo creamos guardando su STOCK MÁXIMO
            val nuevoItem = CarritoItem(
                productoId = producto.id,
                nombre = producto.nombre,
                precio = producto.precio,
                imagen = producto.imagen,
                cantidad = 1,
                stockMaximo = producto.stock // <--- IMPORTANTE: Guardamos el límite
            )
            carritoDao.insertar(nuevoItem)
        }
    }

    // Modificar cantidad desde el carrito (+ o -)
    suspend fun modificarCantidad(item: CarritoItem, sumar: Boolean) {
        if (sumar) {
            // Solo sumamos si hay stock disponible
            if (item.cantidad < item.stockMaximo) {
                carritoDao.insertar(item.copy(cantidad = item.cantidad + 1))
            }
        } else {
            // Restar
            if (item.cantidad > 1) {
                carritoDao.insertar(item.copy(cantidad = item.cantidad - 1))
            } else {
                // Si la cantidad es 1 y restamos, borramos el producto
                carritoDao.eliminar(item.id)
            }
        }
    }

    suspend fun eliminarItem(id: Int) {
        carritoDao.eliminar(id)
    }

    suspend fun vaciar() {
        carritoDao.vaciarCarrito()
    }
}