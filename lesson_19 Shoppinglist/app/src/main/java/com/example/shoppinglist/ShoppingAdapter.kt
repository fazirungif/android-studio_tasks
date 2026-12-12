package com.example.shopping

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.shopping.databinding.ItemShoppingBinding

class ShoppingAdapter(
    private val onToggle: (ShoppingItem) -> Unit,
    private val onDelete: (ShoppingItem) -> Unit,
    private val onQuantityChange: (ShoppingItem, Int) -> Unit
) : ListAdapter<ShoppingItem, ShoppingAdapter.ItemViewHolder>(DiffCallback) {

    class ItemViewHolder(val binding: ItemShoppingBinding) :
        RecyclerView.ViewHolder(binding.root)

    object DiffCallback : DiffUtil.ItemCallback<ShoppingItem>() {
        override fun areItemsTheSame(oldItem: ShoppingItem, newItem: ShoppingItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ShoppingItem, newItem: ShoppingItem): Boolean {
            return oldItem == newItem
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding =
            ItemShoppingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = getItem(position)
        holder.binding.tvName.text = item.name
        holder.binding.cbBought.isChecked = item.bought
        holder.binding.tvName.alpha = if (item.bought) 0.4f else 1f
        holder.binding.tvQuantity.text = item.quantity.toString()
        holder.binding.cbBought.setOnClickListener { onToggle(item) }
        holder.binding.btnDelete.setOnClickListener { onDelete(item) }
        holder.binding.btnPlus.setOnClickListener { onQuantityChange(item, item.quantity + 1) }
        holder.binding.btnMinus.setOnClickListener {
            if (item.quantity > 1) onQuantityChange(item, item.quantity - 1)
        }
    }
}