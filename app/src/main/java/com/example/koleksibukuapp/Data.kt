// File: Data.kt
package com.example.koleksibukuapp

import androidx.annotation.DrawableRes
import com.example.koleksibukuapp.R // Pastikan package R Anda terimport

// 1. Model Data Buku
data class Buku(
    val id: Int,
    val judul: String,
    val penulis: String,
    val genre: String,
    @DrawableRes val ikonId: Int // Resource ID untuk ikon
)

// 2. Data Statis
val daftarBuku = listOf(
    // Ganti R.drawable.xxx dengan resource ID ikon yang Anda tambahkan
    Buku(1, "Dunia Sophie", "Jostein Gaarder", "Filosofi", R.drawable.shopie),
    Buku(2, "Laskar Pelangi", "Andrea Hirata", "Fiksi", R.drawable.laskar_pelangi),
    Buku(3, "Pulang", "Tere Liye", "Fiksi", R.drawable.pulang),
    Buku(4, "Sherlock Holmes", "Arthur C. Doyle", "Misteri", R.drawable.holmes),
    Buku(5, "Laut Bercerita", "Leila S. Chudori", "Sejarah", R.drawable.laut),
    Buku(6, "Atomic Habits", "James Clear", "Non-Fiksi", R.drawable.atomic),
    Buku(7, "Bumi Manusia", "Pramoedya A. Toer", "Sastra", R.drawable.bumi),
    Buku(8, "The Hobbit", "J.R.R. Tolkien", "Fantasi", R.drawable.hobbit),
    Buku(9, "Harry Potter", "J.K. Rowling", "Fantasi", R.drawable.harry),
    Buku(10, "Cantik Itu Luka", "Eka Kurniawan", "Sastra", R.drawable.cantik),
)

// 3. Enum untuk mode tampilan
enum class TampilanMode { LIST, GRID }