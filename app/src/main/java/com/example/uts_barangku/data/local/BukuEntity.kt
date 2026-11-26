package com.example.uts_barangku.data.local

import androidx.room3.Entity
import androidx.room3.PrimaryKey
import com.example.uts_barangku.model.Buku

// Entity = bentuk tabel "buku" di database Room.
@Entity(tableName = "buku")
data class BukuEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,          // kunci utama otomatis
    val judul: String,         // wajib diisi (divalidasi di ViewModel)
    val penulis: String,
    val kategori: String,      // contoh: Novel, Teknologi, Biografi
    val sudahDibaca: Boolean   // false = Belum dibaca, true = Sudah dibaca
)

// Konversi Entity (database) <-> Model (UI)
fun BukuEntity.toBuku(): Buku = Buku(
    id = id,
    judul = judul,
    penulis = penulis,
    kategori = kategori,
    sudahDibaca = sudahDibaca
)

fun Buku.toEntity(): BukuEntity = BukuEntity(
    id = id,
    judul = judul,
    penulis = penulis,
    kategori = kategori,
    sudahDibaca = sudahDibaca
)
