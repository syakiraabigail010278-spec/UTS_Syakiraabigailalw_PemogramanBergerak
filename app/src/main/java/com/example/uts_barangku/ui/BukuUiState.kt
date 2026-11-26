package com.example.uts_barangku.ui

import com.example.uts_barangku.model.Buku

// State untuk layar Daftar & Detail
data class BukuUiState(
    val daftarBuku: List<Buku> = emptyList(),
    val modeRingkas: Boolean = false,
    val isLoading: Boolean = true
) {
    val isKosong: Boolean get() = daftarBuku.isEmpty() && !isLoading
    val jumlahSudahDibaca: Int get() = daftarBuku.count { it.sudahDibaca }
}

// State untuk layar Form Tambah/Ubah
data class FormUiState(
    val idEdit: Long? = null,          // null = mode Tambah, ada isinya = mode Ubah
    val judul: String = "",
    val penulis: String = "",
    val kategori: String = "",
    val sudahDibaca: Boolean = false,
    val errorJudul: String? = null     // pesan validasi
) {
    val isModeEdit: Boolean get() = idEdit != null
}
