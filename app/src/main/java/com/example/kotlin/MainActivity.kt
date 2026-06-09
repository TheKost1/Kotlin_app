package com.example.kotlin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kotlin.adapters.GameServiceAdapter
import com.example.kotlin.data.GameServiceDatabase
import com.example.kotlin.data.repository.ShopRepository
import com.example.kotlin.databinding.ActivityMainBinding
import com.example.kotlin.viewmodel.MainViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainViewModel
    private lateinit var adapter: GameServiceAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val database = GameServiceDatabase.getInstance(this)
        val repository = ShopRepository(database)
        viewModel = MainViewModel(repository)

        setupRecyclerView()
        observeServices()

        binding.btnGoToCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
    }

    private fun setupRecyclerView() {
        adapter = GameServiceAdapter(
            onItemClick = { service ->
                val intent = Intent(this, ItemActivity::class.java)
                intent.putExtra("serviceId", service.id)
                startActivity(intent)
            },
            onAddToCart = { service ->
                viewModel.addToCart(service.id)
                Toast.makeText(this, "${service.name} добавлен в корзину", Toast.LENGTH_SHORT).show()
            }
        )
        binding.rvServices.layoutManager = LinearLayoutManager(this)
        binding.rvServices.adapter = adapter
    }

    private fun observeServices() {
        lifecycleScope.launchWhenStarted {
            viewModel.services.collect { list ->
                adapter.submitList(list)
            }
        }
    }
}