package com.example.salonyapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.salonyapplication.navigation.NavGraph
import com.example.salonyapplication.ui.theme.SalonyApplicationTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SalonyApplicationTheme {
                NavGraph()
            }
        }
    }
}