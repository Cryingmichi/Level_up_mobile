package com.example.level_up.data.repository

import com.example.level_up.data.dao.ProductoDao
import com.example.level_up.data.model.Producto
import kotlinx.coroutines.flow.Flow

class ProductoRepository(private val productoDao: ProductoDao) {

    val productos: Flow<List<Producto>> = productoDao.obtenerProductos()

    suspend fun obtenerProductoPorId(id: String): Producto? {
        return productoDao.obtenerProductoPorId(id)
    }

    suspend fun inicializarDatosSiEsNecesario() {
        val listaInicial = listOf(
            // --- TECLADOS ---
            Producto(
                id = "KB001",
                nombre = "Teclado Wooting 60HE",
                precio = 179990.0,
                descripcion = "El teclado mecánico para gaming definitivo. Con switches magnéticos analógicos.",
                imagen = "https://m.media-amazon.com/images/I/71X8gC7HlCL.jpg",
                categoria = "Teclados", stock = 10, stockCritico = 2
            ),
            Producto(
                id = "KB002",
                nombre = "Razer BlackWidow V3",
                precio = 130491.0,
                descripcion = "Teclado mecánico inalámbrico con iluminación Chroma RGB.",
                imagen = "https://m.media-amazon.com/images/I/815uX7u9VUL.jpg",
                categoria = "Teclados", stock = 15, stockCritico = 3
            ),

            // --- JUEGOS DE MESA ---
            Producto(
                id = "JM001",
                nombre = "Catan",
                precio = 35990.0,
                descripcion = "El juego de estrategia y comercio mundialmente famoso.",
                imagen = "https://devir.cl/wp-content/uploads/2020/09/Catan-El-Juego-Base.jpg",
                categoria = "Juegos de Mesa", stock = 22, stockCritico = 5
            ),
            Producto(
                id = "JM002",
                nombre = "Dixit",
                precio = 25640.0,
                descripcion = "Juego de cartas ilustradas y creatividad para toda la familia.",
                imagen = "https://devir.cl/wp-content/uploads/2020/09/Dixit-Juego-Base.jpg",
                categoria = "Juegos de Mesa", stock = 12, stockCritico = 4
            ),

            // --- ACCESORIOS ---
            Producto(
                id = "MIC001",
                nombre = "Micrófono Blue Yeti X",
                precio = 107991.0,
                descripcion = "Micrófono USB profesional para grabación y streaming.",
                imagen = "https://resource.logitech.com/content/dam/blue/en/products/yeti-x/gallery/yeti-x-gallery-1.png",
                categoria = "Accesorios", stock = 8, stockCritico = 2
            ),
            Producto(
                id = "AUD001",
                nombre = "HyperX Cloud II",
                precio = 79990.0,
                descripcion = "Audífonos con sonido envolvente 7.1 y comodidad de espuma viscoelástica.",
                imagen = "https://m.media-amazon.com/images/I/7120GgUKj3L.jpg",
                categoria = "Accesorios", stock = 30, stockCritico = 5
            ),

            // --- CONSOLAS ---
            Producto(
                id = "CON001",
                nombre = "PlayStation 5",
                precio = 549990.0,
                descripcion = "Consola PS5 edición estándar con lector de discos.",
                imagen = "https://gmedia.playstation.com/is/image/SIEPDC/ps5-product-thumbnail-01-en-14sep21",
                categoria = "Consolas", stock = 5, stockCritico = 1
            ),
            Producto(
                id = "CON002",
                nombre = "Nintendo Switch OLED",
                precio = 349990.0,
                descripcion = "Pantalla OLED de 7 pulgadas, colores intensos y soporte ajustable.",
                imagen = "https://assets.nintendo.com/image/upload/f_auto/q_auto/dpr_2.0/c_scale,w_400/ncom/en_US/switch/site-design-update/hardware/switch/oled-model/gallery/white/01",
                categoria = "Consolas", stock = 8, stockCritico = 2
            ),

            // --- COMPUTADORES / SILLAS ---
            Producto(
                id = "SILLA001",
                nombre = "Silla Gamer Razer Iskur",
                precio = 499990.0,
                descripcion = "Silla ergonómica con soporte lumbar integrado.",
                imagen = "https://m.media-amazon.com/images/I/71Pc87j8LUL.jpg",
                categoria = "Sillas Gamers", stock = 3, stockCritico = 1
            )
        )

        productoDao.insertarProductos(listaInicial)
    }
}