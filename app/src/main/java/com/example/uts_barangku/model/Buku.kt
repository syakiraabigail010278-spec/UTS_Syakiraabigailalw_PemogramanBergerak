package com.example.uts_barangku.model

// Model data yang dipakai oleh UI (layar-layar Compose).
data class Buku(
    val id: Long = 0,
    val judul: String,
    val penulis: String,
    val kategori: String,
    val sudahDibaca: Boolean = false
)
