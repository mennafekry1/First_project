package com.example.salonyapplication.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.salonyapplication.R
import com.example.salonyapplication.navigation.Screen
import com.example.salonyapplication.ui.theme.Pink40

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HairScreen(
    navController: NavController,
    salonName: String = "Mony Salon",
    onNavigateToFavorites: () -> Unit = {},
    onNavigateToHome: () -> Unit = {},
    onNavigateToBookings: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {}
) {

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
                            text = salonName,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )

                    }

                },

                navigationIcon = {

                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {

                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.Black
                        )

                    }

                },

                actions = {
                    IconButton(
                        onClick = {
                            navController.navigate(Screen.Cart.createRoute(salonName)) {
                                launchSingleTop = true
                            }
                        }
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.cart),
                            contentDescription = "Cart",
                            modifier = Modifier
                                .width(22.dp)
                                .height(28.dp)
                        )
                    }
                }

            )

        },

        containerColor = Color.White

    ) { paddingValues ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp, vertical = 20.dp)

        ) {

            Text(
                text = "Select Hairstyle",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = Pink40
            )

            Spacer(modifier = Modifier.height(22.dp))

            HairstyleCard(
                imageRes = R.drawable.hair_mohamed,
                name = "Hairstyle By Mohamed",
                rating = 4.9,
                price = 250
            )

            Spacer(modifier = Modifier.height(16.dp))


            HairstyleCard(
                imageRes = R.drawable.hair_salah,
                name = "Hairstyle By Salah",
                rating = 5.0,
                price = 350
            )

            Spacer(modifier = Modifier.height(16.dp))

            HairstyleCard(
                imageRes = R.drawable.hair_khaled,
                name = "Hairstyle By Khaled",
                rating = 5.0,
                price = 300
            )

            Spacer(modifier = Modifier.height(16.dp))

            HairstyleCard(
                imageRes = R.drawable.hair_youssef,
                name = "Hairstyle By Youssef",
                rating = 5.0,
                price = 250
            )

            Spacer(modifier = Modifier.height(16.dp))

            HairstyleCard(
                imageRes = R.drawable.hair_sandy,
                name = "Hairstyle By Sandy",
                rating = 5.0,
                price = 250
            )

        }

    }

}
@Composable
fun HairstyleCard(
    imageRes: Int,
    name: String,
    rating: Double,
    price: Int
) {

    var isAdded by remember { mutableStateOf(false) }
    var counter by remember { mutableStateOf(0) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFF5F8)
        ),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(id = imageRes),
                contentDescription = name,
                modifier = Modifier
                    .width(96.dp)
                    .height(112.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Image(
                        painter = painterResource(R.drawable.star),
                        contentDescription = "Star",
                        modifier = Modifier.size(16.dp)
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = rating.toString(),
                        fontSize = 13.sp,
                        color = Color.Gray
                    )

                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "$price L.E.",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

            }

            Spacer(modifier = Modifier.width(12.dp))

            Box(
                modifier = Modifier.width(70.dp),
                contentAlignment = Alignment.CenterEnd
            ) {

                if (!isAdded) {

                    Button(
                        onClick = {
                            isAdded = true
                            counter = 1
                        },
                        modifier = Modifier.size(32.dp),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFC85C8E)
                        ),
                        contentPadding = PaddingValues(0.dp)
                    ) {


                        Text(
                            text = "+",
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )

                    }

                } else {

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.End
                    ) {

                        Image(
                            painter = painterResource(R.drawable.minus),
                            contentDescription = "Minus",
                            modifier = Modifier
                                .size(18.dp)
                                .clickable {

                                    if (counter > 1) {
                                        counter--
                                    } else {
                                        counter = 0
                                        isAdded = false
                                    }

                                }
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = counter.toString(),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Image(
                            painter = painterResource(R.drawable.plus),
                            contentDescription = "Plus",
                            modifier = Modifier
                                .size(15.dp)
                                .clickable {
                                    counter++
                                }
                        )

                    }

                }

            }

        }

    }

}
