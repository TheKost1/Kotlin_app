package com.example.kotlin.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.kotlin.data.dao.CartDao
import com.example.kotlin.data.dao.GameServiceDao
import com.example.kotlin.data.entities.CartItemEntity
import com.example.kotlin.data.entities.GameServiceEntity

@Database(
    entities = [GameServiceEntity::class, CartItemEntity::class],
    version = 1,
    exportSchema = false
)
abstract class GameServiceDatabase : RoomDatabase() {
    abstract fun gameServiceDao(): GameServiceDao
    abstract fun cartDao(): CartDao

    companion object {
        @Volatile
        private var INSTANCE: GameServiceDatabase? = null

        fun getInstance(context: Context): GameServiceDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    GameServiceDatabase::class.java,
                    "game_services_db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}