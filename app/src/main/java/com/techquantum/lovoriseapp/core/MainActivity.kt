package com.techquantum.lovoriseapp.core

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Scaffold
import androidx.navigation.compose.rememberNavController
import com.techquantum.lovoriseapp.navigation.AppNavigation
import com.techquantum.lovoriseapp.theme.LovoriseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            LovoriseTheme {
                Scaffold { paddingValues ->
                    AppNavigation(
                        paddingValues = paddingValues,
                        navController = navController
                    )
                }
            }
        }
    }
}