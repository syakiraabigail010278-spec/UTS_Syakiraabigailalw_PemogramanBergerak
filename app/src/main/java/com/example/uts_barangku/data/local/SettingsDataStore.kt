package com.example.uts_barangku.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "daftar_buku_preferences")

// DataStore menyimpan pengaturan Mode tampilan ringkas (ON/OFF).
// Nilainya tetap tersimpan walaupun aplikasi ditutup lalu dibuka lagi.
class SettingsDataStore(private val context: Context) {
    private val MODE_RINGKAS_KEY = booleanPreferencesKey("mode_ringkas")

    // Default false (mode lengkap) kalau belum pernah diatur
    val modeRingkas: Flow<Boolean> = context.dataStore.data
        .map { prefs -> prefs[MODE_RINGKAS_KEY] ?: false }

    suspend fun setModeRingkas(aktif: Boolean) {
        context.dataStore.edit { prefs -> prefs[MODE_RINGKAS_KEY] = aktif }
    }
}
