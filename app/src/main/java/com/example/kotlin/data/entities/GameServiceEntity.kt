package com.example.kotlin.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "game_services")
data class GameServiceEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val description: String,
    val price: Double,
    val imageResId: Int  // для простоты используем ресурс иконки, можно 0
)