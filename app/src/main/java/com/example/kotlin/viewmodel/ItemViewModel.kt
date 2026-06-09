package com.example.kotlin.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlin.data.entities.GameServiceEntity
import com.example.kotlin.data.repository.ShopRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ItemViewModel(
    private val repository: ShopRepository,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _service = MutableStateFlow<GameServiceEntity?>(null)
    val service: StateFlow<GameServiceEntity?> = _service

    private val serviceId: Int = savedStateHandle["serviceId"] ?: -1

    init {
        viewModelScope.launch {
            _service.value = repository.getServiceById(serviceId)
        }
    }

    fun addToCart() {
        viewModelScope.launch {
            if (serviceId != -1) repository.addToCart(serviceId)
        }
    }
}