// File: BukuApp.kt
package com.example.koleksibukuapp

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KoleksiBukuApp(modifier: Modifier = Modifier) {

    // State untuk menyimpan mode tampilan saat ini (LIST atau GRID)
    var tampilanMode by remember { mutableStateOf(TampilanMode.LIST) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Koleksi Buku") },
                actions = {
                    // Tombol untuk mengganti mode tampilan
                    IconButton(onClick = {
                        tampilanMode = if (tampilanMode == TampilanMode.LIST) TampilanMode.GRID else TampilanMode.LIST
                    }) {
                        Icon(
                            imageVector = if (tampilanMode == TampilanMode.LIST) Icons.Filled.GridView else Icons.Filled.List,
                            contentDescription = "Ganti Tampilan"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        // Konten utama (List atau Grid)
        // Kita perlu meneruskan 'innerPadding' agar konten tidak tertutup TopAppBar
        // (Lihat Langkah 4 untuk modifikasi 'LazyLayouts.kt')
        when (tampilanMode) {
            TampilanMode.LIST -> TampilanList(
                bukuList = daftarBuku,
                modifier = Modifier.padding(innerPadding) // Terapkan padding
            )
            TampilanMode.GRID -> TampilanGrid(
                bukuList = daftarBuku,
                modifier = Modifier.padding(innerPadding) // Terapkan padding
            )
        }
    }
}