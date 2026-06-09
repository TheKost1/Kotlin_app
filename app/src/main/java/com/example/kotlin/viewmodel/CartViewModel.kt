package com.example.kotlin.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlin.data.entities.CartItemEntity
import com.example.kotlin.data.entities.GameServiceEntity
import com.example.kotlin.data.repository.ShopRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CartViewModel(private val repository: ShopRepository) : ViewModel() {

    data class CartItemWithDetails(
        val cartItem: CartItemEntity,
        val service: GameServiceEntity
    )

    private val _cartItems = MutableStateFlow<List<CartItemWithDetails>>(emptyList())
    val cartItems: StateFlow<List<CartItemWithDetails>> = _cartItems

    init {
        loadCart()
    }

    private fun loadCart() {
        viewModelScope.launch {
            repository.getCartItems().collect { items ->
                val detailed = mutableListOf<CartItemWithDetails>()
                for (item in items) {
                    val service = repository.getServiceById(item.serviceId)
                    if (service != null) {
                        detailed.add(CartItemWithDetails(item, service))
                    }
                }
                _cartItems.value = detailed
            }
        }
    }

    fun removeItem(serviceId: Int) {
        viewModelScope.launch {
            repository.removeFromCart(serviceId)
            loadCart() // принудительное обновление (или можно полагаться на Flow, но для надёжности)
        }
    }

    fun updateQuantity(serviceId: Int, quantity: Int) {
        viewModelScope.launch {
            repository.updateQuantity(serviceId, quantity)
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            repository.clearCart()
        }
    }
}