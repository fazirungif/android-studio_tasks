package com.example.shopping

data class ShoppingItem(
    val id: Long,
    val name: String,
    val bought: Boolean,
    val quantity: Int = 1
)