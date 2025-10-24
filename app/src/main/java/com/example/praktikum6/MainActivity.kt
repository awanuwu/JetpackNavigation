package com.example.praktikum6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.praktikum6.ui.theme.Praktikum6Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Praktikum6Theme {
                // Surface digunakan sebagai wadah utama agar memenuhi layar
                Surface(modifier = Modifier.fillMaxSize()) {
                    // Membuat NavController untuk mengatur navigasi antar layar
                    val navController = rememberNavController()

                    // Memanggil Navigation Graph yang berisi rute Home, Detail, dan Profile
                    NavGraph(navController = navController)
                }
            }
        }
    }
}
