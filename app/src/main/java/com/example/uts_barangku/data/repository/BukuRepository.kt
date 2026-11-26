package com.example.uts_barangku.data.repository

import com.example.uts_barangku.data.local.BukuDao
import com.example.uts_barangku.data.local.SettingsDataStore
import com.example.uts_barangku.data.local.toBuku
import com.example.uts_barangku.data.local.toEntity
import com.example.uts_barangku.model.Buku
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Repository = satu pintu untuk mengambil/menyimpan data.
// ViewModel tidak perlu tahu data berasal dari Room atau DataStore.
class BukuRepository(
    private val bukuDao: BukuDao,
    private val settingsDataStore: SettingsDataStore
) {
    // ===== Room =====
    val semuaBuku: Flow<List<Buku>> = bukuDao.observeAll()
        .map { list -> list.map { it.toBuku() } }

    suspend fun getBukuById(id: Long): Buku? = bukuDao.getById(id)?.toBuku()

    suspend fun tambahBuku(buku: Buku) = bukuDao.insert(buku.toEntity())

    suspend fun ubahBuku(buku: Buku) = bukuDao.update(buku.toEntity())

    suspend fun hapusBuku(buku: Buku) = bukuDao.delete(buku.toEntity())

    // ===== DataStore =====
    val modeRingkas: Flow<Boolean> = settingsDataStore.modeRingkas

    suspend fun setModeRingkas(aktif: Boolean) = settingsDataStore.setModeRingkas(aktif)
}
