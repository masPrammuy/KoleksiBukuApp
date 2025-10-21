// File: MainActivity.kt
package com.example.koleksibukuapp // <-- Perhatikan: package utama, BUKAN ui.theme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.koleksibukuapp.ui.theme.KoleksiBukuAppTheme // <-- Import Tema Anda

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // 1. Terapkan tema yang sudah Anda buat
            KoleksiBukuAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // 2. Panggil Composable utama aplikasi Anda
                    // (Kita akan buat 'KoleksiBukuApp' di langkah berikutnya)
                    KoleksiBukuApp()
                }
            }
        }
    }
}