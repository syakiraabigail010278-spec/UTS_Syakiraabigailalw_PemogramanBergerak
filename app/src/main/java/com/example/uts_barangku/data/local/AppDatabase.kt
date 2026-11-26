package com.example.uts_barangku.data.local

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers

// Database Room. Data tersimpan di file "daftar_buku_db" di HP,
// jadi tidak hilang walaupun aplikasi ditutup lalu dibuka lagi.
@Database(entities = [BukuEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun bukuDao(): BukuDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        // Singleton: hanya ada satu objek database selama aplikasi berjalan
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder<AppDatabase>(
                    context = context.applicationContext,
                    name = context.getDatabasePath("daftar_buku_db").absolutePath
                )
                    .setDriver(BundledSQLiteDriver())
                    .setQueryCoroutineContext(Dispatchers.IO)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
