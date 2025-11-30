package com.example.level_up.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.level_up.data.dao.CarritoDao
import com.example.level_up.data.dao.ProductoDao
import com.example.level_up.data.dao.ResenaDao
import com.example.level_up.data.model.CarritoItem
import com.example.level_up.data.model.Producto
import com.example.level_up.data.model.Resena
import com.example.level_up.data.model.Usuario

@Database(
    entities = [
        Producto::class,
        CarritoItem::class,
        Usuario::class,
        Resena::class
    ],
    version = 5, // <--- VERSIÓN 5 (CRÍTICO)
    exportSchema = false
)
abstract class ProductoDataBase : RoomDatabase() {

    abstract fun productoDao(): ProductoDao
    abstract fun carritoDao(): CarritoDao
    abstract fun resenaDao(): ResenaDao

    companion object {
        @Volatile
        private var INSTANCE: ProductoDataBase? = null

        fun getDatabase(context: Context): ProductoDataBase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ProductoDataBase::class.java,
                    "producto_database"
                )
                    .fallbackToDestructiveMigration() // Borra y crea de nuevo si cambia la versión
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}