package com.example.salonyapplication.ui.screens
import com.example.salonyapplication.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextFieldDefaults


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LocationScreen(
    onShowSalonsClick: () -> Unit = {}
){
    var government by remember { mutableStateOf(("Egypt")) }
    var city by remember { mutableStateOf(("Tanta")) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(painter=painterResource(id=R.drawable.salonylogoapp), contentDescription = "Logo",
            modifier = Modifier.size(180.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Choose Your Location",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFC85C8E),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Select your city to see available salons",
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            color = Color(0xFF444444),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(28.dp))

        Image(painter = painterResource(
            id=R.drawable.locationsalonyapp),"Location Icon",
            modifier = Modifier.size(100.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text="Government",
            fontSize = 14.sp,
            color = Color(0xFF444444),
            modifier = Modifier.fillMaxWidth()

        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = government,
            onValueChange = {},
            readOnly = true,
            textStyle = LocalTextStyle.current.copy(
                color = Color.Black
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFC85C8E),
                unfocusedBorderColor = Color.Gray,
                focusedTrailingIconColor = Color(0xFFC85C8E),
                unfocusedTrailingIconColor = Color.Gray,
                cursorColor = Color(0xFFC85C8E)
            ),
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = "Dropdown"
                )
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "City/Area",
            color = Color(0xFF444444),
            fontSize = 14.sp,
            modifier = Modifier.fillMaxWidth()

        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = city,
            onValueChange = {},
            readOnly = true,
            textStyle = LocalTextStyle.current.copy(
                color = Color.Black
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFC85C8E),
                unfocusedBorderColor = Color.Gray,
                focusedTrailingIconColor = Color(0xFFC85C8E),
                unfocusedTrailingIconColor = Color.Gray,
                cursorColor = Color(0xFFC85C8E)
            ),
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = "Dropdown"
                )
            }
        )

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = onShowSalonsClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFC85C8E)
            )
        ) {
            Text(
                text="Show Salons",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }








    }
}

