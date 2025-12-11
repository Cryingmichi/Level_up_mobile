package com.example.level_up.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.level_up.data.database.ProductoDataBase
import com.example.level_up.data.model.Producto
import com.example.level_up.data.repository.ProductoRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ProductoViewModel(private val repository: ProductoRepository) : ViewModel() {

    private val _categoriaSeleccionada = MutableStateFlow<String?>(null)
    val categoriaSeleccionada: StateFlow<String?> = _categoriaSeleccionada

    // Combinamos lista y filtro
    val productosUiState: StateFlow<List<Producto>> = combine(
        repository.productos,
        _categoriaSeleccionada
    ) { lista, categoria ->
        if (categoria == null) lista else lista.filter { it.categoria == categoria }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    init {
        // Cargar datos al iniciar
        viewModelScope.launch { repository.inicializarDatosSiEsNecesario() }
    }

    fun seleccionarCategoria(categoria: String?) {
        _categoriaSeleccionada.value = categoria
    }

    suspend fun obtenerProductoPorId(id: String): Producto? {
        return repository.obtenerProductoPorId(id)
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as android.app.Application)
                val db = ProductoDataBase.getDatabase(app)
                val repo = ProductoRepository(db.productoDao())
                ProductoViewModel(repo)
            }
        }
    }
}