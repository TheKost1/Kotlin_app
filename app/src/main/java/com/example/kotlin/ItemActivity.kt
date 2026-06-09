package com.example.kotlin

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.kotlin.data.GameServiceDatabase
import com.example.kotlin.data.repository.ShopRepository
import com.example.kotlin.databinding.ActivityItemBinding
import com.example.kotlin.viewmodel.ItemViewModel
import kotlinx.coroutines.launch

class ItemActivity : AppCompatActivity() {

    private lateinit var binding: ActivityItemBinding
    private lateinit var viewModel: ItemViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityItemBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val serviceId = intent.getIntExtra("serviceId", -1)
        if (serviceId == -1) {
            finish()
            return
        }

        val database = GameServiceDatabase.getInstance(this)
        val repository = ShopRepository(database)
        val savedStateHandle = SavedStateHandle(mapOf("serviceId" to serviceId))

        viewModel = ViewModelProvider(this, object : ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                @Suppress("UNCHECKED_CAST")
                return ItemViewModel(repository, savedStateHandle) as T
            }
        })[ItemViewModel::class.java]

        observeService()

        binding.btnAddToCart.setOnClickListener {
            viewModel.addToCart()
            Toast.makeText(this, "Товар добавлен в корзину", Toast.LENGTH_SHORT).show()
        }
    }

    private fun observeService() {
        lifecycleScope.launch {
            viewModel.service.collect { service ->
                if (service != null) {
                    binding.tvItemName.text = service.name
                    binding.tvItemDescription.text = service.description
                    binding.tvItemPrice.text = "${service.price} ₽"
                }
            }
        }
    }
}