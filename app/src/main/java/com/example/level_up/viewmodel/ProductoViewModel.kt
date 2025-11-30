package com.example.level_up.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.level_up.data.database.ProductoDataBase
import com.example.level_up.data.model.Producto
import com.example.level_up.data.repository.ProductoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProductoViewModel(private val repository: ProductoRepository) : ViewModel() {

    // Estado para la categoría seleccionada (null = "Ver todos")
    private val _categoriaSeleccionada = MutableStateFlow<String?>(null)
    val categoriaSeleccionada: StateFlow<String?> = _categoriaSeleccionada

    // Combinamos la lista completa con el filtro de categoría
    val productosUiState: StateFlow<List<Producto>> = combine(
        repository.productos,
        _categoriaSeleccionada
    ) { lista, categoria ->
        if (categoria == null) {
            lista // Si no hay filtro, devolvemos todo
        } else {
            lista.filter { it.categoria == categoria } // Filtramos
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    init {
        inicializarBaseDeDatos()
    }

    private fun inicializarBaseDeDatos() {
        viewModelScope.launch { repository.inicializarDatosSiEsNecesario() }
    }

    // Función para cambiar el filtro desde la UI
    fun seleccionarCategoria(categoria: String?) {
        _categoriaSeleccionada.value = categoria
    }

    // Obtener un solo producto para el detalle
    suspend fun obtenerProductoPorId(id: String): Producto? {
        return repository.obtenerProductoPorId(id)
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as android.app.Application)
                val database = ProductoDataBase.getDatabase(application)
                val repository = ProductoRepository(database.productoDao())
                ProductoViewModel(repository)
            }
        }
    }
}