// File: BukuItem.kt
package com.example.koleksibukuapp

import androidx.compose.foundation.Image // <-- IMPORT INI
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip // <-- IMPORT INI
import androidx.compose.ui.layout.ContentScale // <-- IMPORT INI
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Item untuk LazyColumn
@Composable
fun BukuListItem(buku: Buku) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // --- AWAL PERUBAHAN ---
            Image(
                painter = painterResource(id = buku.ikonId),
                contentDescription = buku.judul,
                modifier = Modifier
                    .width(60.dp) // Beri lebar yang pas
                    .aspectRatio(2f / 3f) // Aspek rasio sampul buku (2:3)
                    .clip(MaterialTheme.shapes.small), // Beri sedikit lengkungan
                contentScale = ContentScale.Crop // Agar gambar mengisi area
            )
            // --- AKHIR PERUBAHAN ---

            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = buku.judul,
                    style = MaterialTheme.typography.titleMedium,
                )
                Text(
                    text = "Oleh: ${buku.penulis}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// Item untuk LazyVerticalGrid
@Composable
fun BukuGridItem(buku: Buku) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.7f), // Sesuaikan rasio Card agar pas untuk sampul
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                // Hapus padding agar gambar bisa 'full-bleed' di atas
                .padding(0.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            // Ubah agar teks rata di bawah
            verticalArrangement = Arrangement.Top
        ) {
            // --- AWAL PERUBAHAN ---
            // Elemen Visual (Gambar Sampul)
            Image(
                painter = painterResource(id = buku.ikonId),
                contentDescription = buku.judul,
                modifier = Modifier
                    .fillMaxWidth()
                    // Buat gambar mengambil sebagian besar ruang
                    .weight(1f),
                // Gambar akan mengisi lebar dan dipotong agar pas
                contentScale = ContentScale.Crop
            )
            // --- AKHIR PERUBAHAN ---

            // Beri padding hanya untuk teks
            Column(modifier = Modifier.padding(8.dp)) {
                // Teks (Judul)
                Text(
                    text = buku.judul,
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(4.dp))
                // Teks (Penulis)
                Text(
                    text = buku.penulis,
                    textAlign = TextAlign.Center,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}