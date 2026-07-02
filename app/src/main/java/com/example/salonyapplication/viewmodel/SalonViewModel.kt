package com.example.salonyapplication.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.salonyapplication.R
import com.example.salonyapplication.model.Salon

class SalonViewModel : ViewModel() {

    val salons = mutableStateListOf(
        Salon(1, "Mony Salon", 5.0, 120, ".5 km away", true, R.drawable.mony_salon),
        Salon(2, "Rawdah Salon", 5.0, 96, "1.5 km away", true, R.drawable.rawdah_salon),
        Salon(3, "Special Offers", 0.0, 0, "We make sure you get the offer you need at best prices", false, R.drawable.special_offers),
        Salon(4, "Sela Salon", 4.8, 250, "2.5 km away", false, R.drawable.sela_salon),
        Salon(5, "Rahma Salon", 4.6, 87, "3.0 km away", false, R.drawable.rahma_salon)
    )

    fun toggleFavorite(id: Int) {
        val index = salons.indexOfFirst { it.id == id }
        if (index != -1) {
            salons[index] = salons[index].copy(
                isFavorite = !salons[index].isFavorite
            )
        }
    }

    fun getFavoriteSalons(): List<Salon> {
        return salons.filter { it.isFavorite }
    }
}