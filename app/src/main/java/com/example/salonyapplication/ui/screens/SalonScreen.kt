package com.example.salonyapplication.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.salonyapplication.R
import com.example.salonyapplication.model.Salon

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SalonScreen(
    salonId: Int,
    onBackClick: () -> Unit,
    onServiceClick: (String) -> Unit,
    isFavorite: Boolean,
    onFavoriteToggle: () -> Unit
) {

    val pinkColor = Color(0xFFC25975)

    val salon = when (salonId) {
        1 -> Salon(1, "Mony Salon", 5.0, 120, ".5 km away", true, R.drawable.mony_salon)
        2 -> Salon(2, "Rawdah Salon", 5.0, 96, "1.5 km away", true, R.drawable.rawdah_salon)
        4 -> Salon(4, "Sela Salon", 4.8, 250, "2.5 km away", false, R.drawable.sela_salon)
        5 -> Salon(5, "Rahma Salon", 4.6, 87, "3.0 km away", false, R.drawable.rahma_salon)
        else -> Salon(1, "Mony Salon", 5.0, 120, ".5 km away", true, R.drawable.mony_salon)
    }

    val servicesList = listOf(
        "Hair Style" to R.drawable.hairstyle,
        "Spa" to R.drawable.spa,
        "Nails" to R.drawable.nails,
        "Makeup" to R.drawable.makeup
    )

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF9F4F5)
                ),
                title = {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = salon.name,
                            color = Color.Black,
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp,
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.Black
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onFavoriteToggle) {
                        Icon(
                            imageVector = if (isFavorite)
                                Icons.Filled.Favorite
                            else
                                Icons.Filled.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = if (isFavorite) pinkColor else Color.Gray
                        )
                    }
                }
            )
        },
        containerColor = Color(0xFFF9F4F5)
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            Image(
                painter = painterResource(id = salon.imageResId),
                contentDescription = "Salon Photo",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Glow with confidence every day",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 20.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = FontFamily.Serif,
                color = pinkColor
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Services:",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(servicesList) { service ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.clickable {
                            onServiceClick(service.first)
                        }
                    ) {

                        Text(
                            text = service.first,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = pinkColor,
                            fontFamily = FontFamily.Serif,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        Image(
                            painter = painterResource(id = service.second),
                            contentDescription = service.first,
                            modifier = Modifier
                                .size(140.dp)
                                .clip(RoundedCornerShape(16.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }
        }
    }
}