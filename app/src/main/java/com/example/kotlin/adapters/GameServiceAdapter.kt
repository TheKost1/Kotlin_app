package com.example.kotlin.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.kotlin.data.entities.GameServiceEntity
import com.example.kotlin.databinding.ItemServiceBinding

class GameServiceAdapter(
    private val onItemClick: (GameServiceEntity) -> Unit,
    private val onAddToCart: (GameServiceEntity) -> Unit
) : RecyclerView.Adapter<GameServiceAdapter.ViewHolder>() {

    private var items = listOf<GameServiceEntity>()

    fun submitList(list: List<GameServiceEntity>) {
        items = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemServiceBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.bind(item, onItemClick, onAddToCart)
    }

    override fun getItemCount(): Int = items.size

    class ViewHolder(private val binding: ItemServiceBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: GameServiceEntity, onItemClick: (GameServiceEntity) -> Unit, onAddToCart: (GameServiceEntity) -> Unit) {
            binding.tvName.text = item.name
            binding.tvPrice.text = "${item.price} ₽"
            binding.root.setOnClickListener { onItemClick(item) }
            binding.btnAddToCart.setOnClickListener { onAddToCart(item) }
        }
    }
}