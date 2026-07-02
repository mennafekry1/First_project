package com.example.salonyapplication.model

data class Salon(
    val id: Int,
    val name: String,
    val rating: Double,
    val reviewsCount: Int,
    val distance: String,
    val isOpen: Boolean,
    val imageResId: Int,
    val isFavorite: Boolean = false
)