package com.example.kotlin.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.kotlin.data.entities.CartItemEntity
import com.example.kotlin.databinding.ItemCartBinding
import com.example.kotlin.viewmodel.CartViewModel

class CartAdapter(
    private val onQuantityChange: (CartItemEntity, Int) -> Unit,
    private val onRemove: (CartItemEntity) -> Unit
) : RecyclerView.Adapter<CartAdapter.ViewHolder>() {

    private var items = listOf<CartViewModel.CartItemWithDetails>()

    fun submitList(list: List<CartViewModel.CartItemWithDetails>) {
        items = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCartBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    inner class ViewHolder(private val binding: ItemCartBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: CartViewModel.CartItemWithDetails) {
            binding.tvCartItemName.text = item.service.name
            val total = item.service.price * item.cartItem.quantity
            binding.tvCartItemPrice.text = String.format("%.2f ₽", total)

            // Настройка NumberPicker
            binding.npQuantity.apply {
                minValue = 1
                maxValue = 99
                value = item.cartItem.quantity
                wrapSelectorWheel = false
                setOnValueChangedListener { _, _, newVal ->
                    onQuantityChange(item.cartItem, newVal)
                }
            }

            binding.btnRemove.setOnClickListener {
                onRemove(item.cartItem)
            }
        }
    }
}