package com.example.kotlin

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kotlin.adapters.CartAdapter
import com.example.kotlin.data.GameServiceDatabase
import com.example.kotlin.data.repository.ShopRepository
import com.example.kotlin.databinding.ActivityCartBinding
import com.example.kotlin.viewmodel.CartViewModel
import kotlinx.coroutines.launch

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private lateinit var viewModel: CartViewModel
    private lateinit var adapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val database = GameServiceDatabase.getInstance(this)
        val repository = ShopRepository(database)
        viewModel = CartViewModel(repository)

        setupRecyclerView()
        observeCart()

        binding.btnClearCart.setOnClickListener {
            viewModel.clearCart()
        }
    }

    private fun setupRecyclerView() {
        adapter = CartAdapter(
            onQuantityChange = { cartItem, newQuantity ->
                viewModel.updateQuantity(cartItem.serviceId, newQuantity)
            },
            onRemove = { cartItem ->
                viewModel.removeItem(cartItem.serviceId)
            }
        )
        binding.rvCart.layoutManager = LinearLayoutManager(this)
        binding.rvCart.adapter = adapter
    }

    private fun observeCart() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.cartItems.collect { items ->
                    adapter.submitList(items)
                    val total = items.sumOf { it.service.price * it.cartItem.quantity }
                    binding.tvTotalPrice.text = "Общая сумма: $total ₽"
                }
            }
        }
    }
}