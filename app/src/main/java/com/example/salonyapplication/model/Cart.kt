package com.example.salonyapplication.model

data class CartItem(
    val id: Int,
    val name: String,
    val price: Double,
    val imageRes: Int,
    val rating: Double,
    var quantity: Int = 1
)