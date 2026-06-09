package com.example.kotlin.data.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import androidx.room.Index

@Entity(
    tableName = "cart_items",
    indices = [Index(value = ["serviceId"])],
    foreignKeys = [ForeignKey(
        entity = GameServiceEntity::class,
        parentColumns = ["id"],
        childColumns = ["serviceId"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class CartItemEntity(
    @PrimaryKey(autoGenerate = true)
    val cartId: Int = 0,
    val serviceId: Int,
    val quantity: Int = 1
)