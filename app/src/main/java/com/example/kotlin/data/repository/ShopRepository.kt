package com.example.kotlin.data.repository

import com.example.kotlin.data.GameServiceDatabase
import com.example.kotlin.data.entities.CartItemEntity
import com.example.kotlin.data.entities.GameServiceEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class ShopRepository(private val db: GameServiceDatabase) {

    // Услуги
    fun getAllServices(): Flow<List<GameServiceEntity>> = db.gameServiceDao().getAllServices()

    suspend fun getServiceById(id: Int): GameServiceEntity? =
        db.gameServiceDao().getServiceById(id)

    suspend fun addSampleServices() {
        val existing = db.gameServiceDao().getAllServices().first()
        if (existing.isEmpty()) {
            val services = listOf(
                GameServiceEntity(name = "Буст ранга", description = "Поднимем ваш ранг за 2 дня", price = 1999.0, imageResId = 0),
                GameServiceEntity(name = "ПВЕ помощь", description = "Прохождение сложных рейдов", price = 1499.0, imageResId = 0),
                GameServiceEntity(name = "Игровая валюта", description = "1000 золотых монет", price = 499.0, imageResId = 0)
            )
            services.forEach { db.gameServiceDao().insert(it) }
        }
    }

    // Корзина
    fun getCartItems(): Flow<List<CartItemEntity>> = db.cartDao().getAllCartItems()

    suspend fun addToCart(serviceId: Int) {
        val existing = db.cartDao().getCartItemByServiceId(serviceId)
        if (existing == null) {
            db.cartDao().insert(CartItemEntity(serviceId = serviceId, quantity = 1))
        } else {
            db.cartDao().updateQuantity(serviceId, existing.quantity + 1)
        }
    }

    suspend fun removeFromCart(serviceId: Int) {
        db.cartDao().deleteByServiceId(serviceId)
    }

    suspend fun updateQuantity(serviceId: Int, quantity: Int) {
        if (quantity <= 0) {
            removeFromCart(serviceId)
        } else {
            db.cartDao().updateQuantity(serviceId, quantity)
        }
    }

    suspend fun clearCart() {
        val items = db.cartDao().getAllCartItems().first()
        items.forEach { db.cartDao().delete(it) }
    }
}