package com.example.salonyapplication.ui.screens
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
fun SpaScreen(
    navController: NavController,
    salonName: String
)
{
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
                            color = Color.Black,
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp,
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

            modifier = Modifier.fillMaxWidth()
                .padding(paddingValues)
                .padding(horizontal = 20.dp, vertical = 20.dp)
        ) {
            Text(
                text = "Spa",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = Pink40,
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(modifier = Modifier.height(24.dp))

            SpaCard(
                imageRes = R.drawable.spa,
                type = "Body Scrub & Body Care",
                rating = 4.9,
                price = 1200
            )

            Spacer(modifier = Modifier.height(16.dp))

            SpaCard(
                imageRes = R.drawable.spa,
                type = "Massage",
                rating = 5.0,
                price = 800
            )

            Spacer(modifier = Modifier.height(16.dp))

            SpaCard(
                imageRes = R.drawable.spa,
                type = "Facial",
                rating = 5.0,
                price = 600
            )

        }
    }
}
@Composable
fun SpaCard(
    imageRes: Int,
    type : String,
    rating: Double,
    price: Int
){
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
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(12.dp)
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = type,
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
                    text = type,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painterResource(R.drawable.star), "Star Icon",
                        Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = rating.toString(),
                        fontSize = 13.sp,
                        color = Color.Gray
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "$price L.E.",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.weight(1f))


                }
            }
            Row(
                modifier = Modifier.width(100.dp),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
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
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        Image(
                            painterResource(R.drawable.minus), "Trash Icon",
                            Modifier
                                .size(18.dp)
                                .clickable {
                                    if(counter>1){
                                        counter--
                                    } else{
                                        isAdded = false
                                        counter = 0
                                    }
                                }
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = counter.toString(),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Image(
                            painterResource(R.drawable.plus), "Plus Icon",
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
