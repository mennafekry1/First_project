package com.example.salonyapplication.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign

data class CartItem(
    val id: Int,
    val name: String,
    val price: Double,
    val imageRes: Int,
    val rating: String = "4.9",
    val quantity: Int = 1
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    navController: NavController,
    salonName: String
) {

    var cartItems by remember {
        mutableStateOf(
            listOf(
                CartItem(1, "Hairstyle By Mohamed", 250.0, R.drawable.hair_mohamed, "4.9"),
                CartItem(2, "Nails By Soha", 250.0, R.drawable.nails_soha, "5.0")
            )
        )
    }

    var selectedTime by remember { mutableStateOf("") }

    val times = listOf(
        "9:00 AM",
        "9:30 AM",
        "10:00 AM",
        "10:30 AM"
    )

    Scaffold(
        containerColor = Color.White,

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
                            color = Color.Black,
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp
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
                            Icons.Default.ArrowBack,
                            contentDescription = null,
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
                            painter = painterResource(id = R.drawable.cart2),
                            contentDescription = "Cart",
                            modifier = Modifier
                                .width(22.dp)
                                .height(28.dp)
                        )
                    }
                }
            )
        }
    )


    { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        )
        {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Confirm Booking",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Pink40,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(20.dp))
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(cartItems) { item ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFFFF5F8)
                        )
                    ) {

                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Image(
                                painter = painterResource(item.imageRes),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(120.dp)
                                    .clip(RoundedCornerShape(12.dp))
                            )

                            Spacer(modifier = Modifier.width(10.dp))

                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.Center
                            ) {

                                Text(
                                    text = item.name,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    maxLines = 3
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = "⭐ ${item.rating}",
                                    color = Color(0xFFFFB300),
                                    fontSize = 13.sp
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = "${item.price} L.E.",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                            }

                            Column(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .width(95.dp),
                                horizontalAlignment = Alignment.End
                            ) {

                                Spacer(modifier = Modifier.weight(1f))

                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    Box(
                                        modifier = Modifier.size(28.dp),
                                        contentAlignment = Alignment.Center
                                    ) {

                                        if (item.quantity == 1) {

                                            Icon(
                                                imageVector = Icons.Default.Delete,
                                                contentDescription = null,
                                                tint = Color.Red,
                                                modifier = Modifier
                                                    .size(20.dp)
                                                    .clickable {
                                                        cartItems =
                                                            cartItems.filter { it.id != item.id }
                                                    }
                                            )

                                        } else {

                                            Text(
                                                text = "-",
                                                fontSize = 35.sp,
                                                color = Pink40,
                                                modifier = Modifier.clickable {
                                                    cartItems = cartItems.map {
                                                        if (it.id == item.id)
                                                            it.copy(quantity = it.quantity - 1)
                                                        else it
                                                    }
                                                }
                                            )
                                        }
                                    }

                                    Box(
                                        modifier = Modifier
                                            .width(34.dp)
                                            .height(28.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "${item.quantity}",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }

                                    Box(
                                        modifier = Modifier.size(28.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "+",
                                            fontSize = 20.sp,
                                            color = Pink40,
                                            modifier = Modifier.clickable {
                                                cartItems = cartItems.map {
                                                    if (it.id == item.id)
                                                        it.copy(quantity = it.quantity + 1)
                                                    else it
                                                }
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }


                item {

                    Spacer(modifier = Modifier.height(10.dp))

                    Divider(color = Color.LightGray, thickness = 1.dp)

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Total ${cartItems.sumOf { it.price * it.quantity }} L.E.",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Available Time",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {

                        times.chunked(2).forEach { rowTimes ->

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {

                                rowTimes.forEach { time ->

                                    val selected = selectedTime == time

                                    OutlinedButton(
                                        onClick = { selectedTime = time },
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(14.dp),
                                        colors = ButtonDefaults.outlinedButtonColors(
                                            containerColor =
                                                if (selected) Pink40 else Color.White
                                        )
                                    ) {
                                        Text(
                                            text = time,
                                            color = if (selected) Color.White else Color.Black,
                                            fontSize = 13.sp
                                        )
                                    }
                                }

                                if (rowTimes.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))
                }
            }

            Button(
                onClick = {
                    navController.navigate(Screen.Home.route)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(Pink40),
                shape = RoundedCornerShape(28.dp)
            ) {
                Text(
                    text = "Confirm",
                    fontSize = 18.sp,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(14.dp))
        }
    }
}