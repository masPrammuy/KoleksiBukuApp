// File: LazyLayouts.kt
package com.example.koleksibukuapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier // <-- Pastikan import ini ada
import androidx.compose.ui.unit.dp

// Tampilan List menggunakan LazyColumn
@Composable
fun TampilanList(bukuList: List<Buku>, modifier: Modifier = Modifier) { // <-- TAMBAH modifier
    LazyColumn(
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = modifier.fillMaxSize() // <-- GUNAKAN modifier
    ) {
        items(bukuList, key = { it.id }) { buku ->
            BukuListItem(buku = buku)
        }
    }
}

// Tampilan Grid menggunakan LazyVerticalGrid
@Composable
fun TampilanGrid(bukuList: List<Buku>, modifier: Modifier = Modifier) { // <-- TAMBAH modifier
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.fillMaxSize() // <-- GUNAKAN modifier
    ) {
        items(bukuList, key = { it.id }) { buku ->
            BukuGridItem(buku = buku)
        }
    }
}