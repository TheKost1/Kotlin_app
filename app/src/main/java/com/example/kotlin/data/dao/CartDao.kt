package com.example.kotlin.data.dao

import androidx.room.*
import com.example.kotlin.data.entities.CartItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {
    @Query("SELECT * FROM cart_items")
    fun getAllCartItems(): Flow<List<CartItemEntity>>

    @Query("SELECT * FROM cart_items WHERE serviceId = :serviceId")
    suspend fun getCartItemByServiceId(serviceId: Int): CartItemEntity?

    @Insert
    suspend fun insert(item: CartItemEntity)

    @Delete
    suspend fun delete(item: CartItemEntity)

    @Query("DELETE FROM cart_items WHERE serviceId = :serviceId")
    suspend fun deleteByServiceId(serviceId: Int)

    @Query("UPDATE cart_items SET quantity = :quantity WHERE serviceId = :serviceId")
    suspend fun updateQuantity(serviceId: Int, quantity: Int)
}