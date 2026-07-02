package com.example.salonyapplication.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.salonyapplication.R
import com.example.salonyapplication.model.UserProfile

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavController,
                  onNavigateToFavorites: () -> Unit = {},
                  onNavigateToHome: () -> Unit = {},
                  onNavigateToBookings: () -> Unit = {},
                  onNavigateToProfile: () -> Unit = {})
{
    val userData = UserProfile(
        fullName = "Menna Fekry",
        birthDate = "18/1/2007",
        phoneNumber = "01002009059",
        email = "Mennafekry181@gmail.com"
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
                            text = "Account",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black,
                            modifier = Modifier.padding(end = 48.dp)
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
                            contentDescription = "Back",
                            tint = Color.Black
                        )
                    }
                },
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
                        painter = painterResource(id = R.drawable.favorite_icon),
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
                        painter = painterResource(id = R.drawable.profile_icon2),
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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .size(100.dp)
                    .border(
                        1.dp,
                        Color(0xFFC25975),
                        CircleShape
                    )
                    .background(
                        Color.White,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.profile_icon3),
                    contentDescription = "Profile Picture",
                    modifier = Modifier.size(50.dp)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            ProfileField("Full Name", userData.fullName)
            ProfileField("Birth Date", userData.birthDate)
            ProfileField("Phone Number", userData.phoneNumber)
            ProfileField("Email", userData.email)
        }
    }
}

@Composable
fun ProfileField(
    label: String,
    value: String
) {

    Column(
        modifier = Modifier.padding(vertical = 12.dp)
    ) {

        Text(
            text = label,
            color = Color.Gray,
            fontSize = 14.sp,
            modifier = Modifier.padding(start = 4.dp, bottom = 4.dp)
        )

        OutlinedTextField(
            value = value,
            onValueChange = {},
            readOnly = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            textStyle = TextStyle(
                fontSize = 16.sp,
                color = Color.Black
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFC66087),
                unfocusedBorderColor = Color(0xFFF5F5F5),
                focusedContainerColor = Color(0xFFFAFAFA),
                unfocusedContainerColor = Color(0xFFFAFAFA)
            )
        )
    }
}