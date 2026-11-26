package com.example.uts_barangku.data.local

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow

// DAO = daftar perintah (query) untuk tabel "buku".
@Dao
interface BukuDao {
    // Flow: daftar otomatis ter-update setiap ada perubahan data
    @Query("SELECT * FROM buku ORDER BY judul COLLATE NOCASE ASC")
    fun observeAll(): Flow<List<BukuEntity>>

    @Query("SELECT * FROM buku WHERE id = :id")
    suspend fun getById(id: Long): BukuEntity?

    @Insert
    suspend fun insert(buku: BukuEntity)

    @Update
    suspend fun update(buku: BukuEntity)

    @Delete
    suspend fun delete(buku: BukuEntity)
}
