package com.example.kotlin.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlin.data.entities.GameServiceEntity
import com.example.kotlin.data.repository.ShopRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel(private val repository: ShopRepository) : ViewModel() {

    private val _services = MutableStateFlow<List<GameServiceEntity>>(emptyList())
    val services: StateFlow<List<GameServiceEntity>> = _services

    init {
        viewModelScope.launch {
            repository.getAllServices().collect { list ->
                _services.value = list
            }
        }
        // Предзаполнение базы
        viewModelScope.launch {
            repository.addSampleServices()
        }
    }

    fun addToCart(serviceId: Int) {
        viewModelScope.launch {
            repository.addToCart(serviceId)
        }
    }
}