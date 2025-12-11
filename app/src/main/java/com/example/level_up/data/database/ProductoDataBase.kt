package com.example.level_up.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.level_up.data.dao.ProductoDao
import com.example.level_up.data.model.Producto

// ⚠️ IMPORTANTE: En "entities" SOLO debe estar [Producto::class]
// Si dice [Producto::class, Resena::class], BORRA ", Resena::class"
@Database(entities = [Producto::class], version = 1, exportSchema = false)
abstract class ProductoDataBase : RoomDatabase() {

    abstract fun productoDao(): ProductoDao
    // ⚠️ Si aquí abajo había una línea "abstract fun resenaDao()...", ¡BORRALA!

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
                    .fallbackToDestructiveMigration() // Esto borra la DB vieja para evitar choques
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}