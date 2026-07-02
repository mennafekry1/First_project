package com.example.salonyapplication.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.salonyapplication.R
import com.example.salonyapplication.viewmodel.SalonViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.foundation.background
@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun FavoritesScreen(
    navController: NavController,
    viewModel: SalonViewModel = viewModel(),
    onNavigateToFavorites: () -> Unit = {},
    onNavigateToHome: () -> Unit = {},
    onNavigateToBookings: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {}
) {

    val favoriteSalons = viewModel.getFavoriteSalons()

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
                            text = "Favorites",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black,
                            modifier = Modifier.padding(end = 48.dp)
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() }
                    ) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.Black
                        )
                    }
                }
            )
        },

        bottomBar = {
            BottomAppBar(
                containerColor = Color(0xFFFFF5F6),
                contentPadding = PaddingValues(horizontal = 40.dp),
                modifier = Modifier.height(65.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.homei_con),
                        contentDescription = "Home",
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { onNavigateToHome() }
                    )

                    Image(
                        painter = painterResource(id = R.drawable.favorite_icon2),
                        contentDescription = "Favorites",
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { onNavigateToFavorites() }
                    )

                    Image(
                        painter = painterResource(id = R.drawable.bookings_icon),
                        contentDescription = "Bookings",
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { onNavigateToBookings() }
                    )

                    Image(
                        painter = painterResource(id = R.drawable.profile_icon),
                        contentDescription = "Profile",
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { onNavigateToProfile() }
                    )
                }
            }
        },

        containerColor = Color.White

    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            if (favoriteSalons.isEmpty()) {

                Text(
                    text = "No favorite salons ❤️",
                    modifier = Modifier.align(Alignment.Center)
                )

            } else {

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {

                    items(
                        favoriteSalons.filter { it.name != "Special Offers" }
                    ) { salon ->

                        SalonCard(
                            salon = salon,
                            isFavorite = salon.isFavorite,
                            onFavoriteToggle = {
                                viewModel.toggleFavorite(salon.id)
                            },
                            onClick = {
                                navController.navigate(
                                    "salon/${salon.id}"
                                )
                            }
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }
            }
        }
    }
}