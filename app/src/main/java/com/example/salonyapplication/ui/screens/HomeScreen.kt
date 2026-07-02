package com.example.salonyapplication.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.salonyapplication.R
import com.example.salonyapplication.model.Salon
import com.example.salonyapplication.ui.theme.Pink40
import com.example.salonyapplication.ui.theme.PinkColor
import com.example.salonyapplication.viewmodel.SalonViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    viewModel: SalonViewModel,
    onSalonClick: (Salon) -> Unit,
    onNavigateToFavorites: () -> Unit = {},
    onNavigateToHome: () -> Unit = {},
    onNavigateToBookings: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {}
) {

    var searchQuery by remember { mutableStateOf("") }

    val filteredSalons = viewModel.salons.filter {
        it.name.contains(searchQuery, ignoreCase = true)
    }

    Scaffold(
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
                    Image(painter = painterResource(id = R.drawable.home_icon2), contentDescription = "Home", modifier = Modifier.size(24.dp).clickable { onNavigateToHome() }
                    )

                    Image(painter = painterResource(id = R.drawable.favorite_icon), contentDescription = "Favorites", modifier = Modifier.size(24.dp).clickable { onNavigateToFavorites() }
                    )

                    Image(painter = painterResource(id = R.drawable.bookings_icon), contentDescription = "Bookings", modifier = Modifier.size(24.dp).clickable { onNavigateToBookings() }
                    )

                    Image(painter = painterResource(id = R.drawable.profile_icon), contentDescription = "Profile", modifier = Modifier.size(24.dp).clickable { onNavigateToProfile() }
                    )
                }
            }
        },
        containerColor = Color.White
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp, start = 24.dp, end = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.salonylogoapp2),
                        contentDescription = "Salony Logo",
                        modifier = Modifier.size(80.dp),
                        contentScale = ContentScale.Fit
                    )

                    Column(
                        modifier = Modifier.wrapContentWidth(Alignment.End),
                        horizontalAlignment = Alignment.Start
                    ) {

                        Text(
                            text = "Hello, Menna",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.SansSerif,
                            color = Color(0xFF1A1A1A)
                        )

                        Spacer(modifier = Modifier.height(2.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Image(
                                painter = painterResource(id = R.drawable.locationsalonyapp),
                                contentDescription = "Location",
                                modifier = Modifier.size(11.dp)
                            )

                            Spacer(modifier = Modifier.width(4.dp))

                            Text(
                                text = "Tanta",
                                fontSize = 11.sp,
                                color = Color(0xFF7A7A7A),
                                fontFamily = FontFamily.SansSerif
                            )
                        }
                    }
                }
            }

            stickyHeader {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(horizontal = 24.dp, vertical = 8.dp)
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = {
                            Text(
                                "search...",
                                color = Color(0xFFC4C4C4),
                                fontSize = 14.sp,
                                fontFamily = FontFamily.SansSerif
                            )
                        },
                        leadingIcon = {
                            Image(
                                painter = painterResource(id = R.drawable.search_icon),
                                contentDescription = "Search",
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        trailingIcon = {
                            Image(
                                painter = painterResource(id = R.drawable.filter_icon),
                                contentDescription = "Filter",
                                modifier = Modifier.size(24.dp)
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(1.dp, RoundedCornerShape(14.dp))
                            .background(Color.White, RoundedCornerShape(14.dp)),
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black,
                            cursorColor = Color.Black,
                            focusedBorderColor = Color(0xFFF0F0F0),
                            unfocusedBorderColor = Color(0xFFF0F0F0),
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        ),
                        singleLine = true
                    )
                }
            }

            item {
                Text(
                    text = "Nearby Salons",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.SansSerif,
                    color = Color(0xFF1A1A1A),
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
            }

            items(filteredSalons) { salon ->
                Box(modifier = Modifier.padding(horizontal = 24.dp)) {
                    val isFavorite = salon.isFavorite
                    SalonCard(
                        salon = salon,
                        isFavorite = isFavorite,
                        onFavoriteToggle = {
                            viewModel.toggleFavorite(salon.id)
                        },
                        onClick = { onSalonClick(salon) }
                    )
                }
            }
        }
    }
}

@Composable
fun SalonCard(
    salon: Salon,
    isFavorite: Boolean,
    onFavoriteToggle: () -> Unit,
    onClick: () -> Unit
) {
    val isSpecialOffer = salon.name == "Special Offers"
    val cardBgColor = if (isSpecialOffer) Color(0xFFEFEFEF) else Color(0xFFFFF5F6)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(135.dp)
            .clickable(enabled = !isSpecialOffer) {
                onClick()
            },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = cardBgColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(id = salon.imageResId),
                contentDescription = salon.name,
                modifier = Modifier
                    .fillMaxHeight()
                    .width(if (isSpecialOffer) 136.dp else 160.dp)
                    .padding(6.dp)
                    .clip(RoundedCornerShape(20.dp)),
                contentScale = ContentScale.FillBounds
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = if (isSpecialOffer) Arrangement.Center else Arrangement.SpaceBetween
            ) {

                if (isSpecialOffer) {

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.Center
                    ) {

                        Text(
                            text = salon.name,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Black,
                            fontFamily = FontFamily.SansSerif,
                            color = Color(0xFF1A1A1A)
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = salon.distance,
                            fontSize = 13.sp,
                            color = Color(0xFF555555),
                            fontFamily = FontFamily.SansSerif,
                            lineHeight = 16.sp,
                            fontWeight = FontWeight.Normal
                        )
                    }

                } else {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "⭐ ${salon.rating} (${salon.reviewsCount})",
                            fontSize = 11.sp,
                            color = Color(0xFF7A7A7A),
                            fontFamily = FontFamily.SansSerif
                        )
                    }

                    Text(
                        text = salon.name,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        fontFamily = FontFamily.SansSerif,
                        color = Color(0xFF1A1A1A)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {

                        Text(
                            text = salon.distance,
                            fontSize = 13.sp,
                            color = Color(0xFF8A8A8A),
                            fontFamily = FontFamily.SansSerif,
                            lineHeight = 16.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = 8.dp)
                        )

                        Box(
                            modifier = Modifier.align(Alignment.CenterVertically),
                            contentAlignment = Alignment.Center
                        ) {
                            IconButton(
                                onClick = { onFavoriteToggle() },
                                modifier = Modifier.size(30.dp)
                            ) {
                                Icon(
                                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                    contentDescription = "Favorite",
                                    tint = if (isFavorite) Pink40 else Color.Gray
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}