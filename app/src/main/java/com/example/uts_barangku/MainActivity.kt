package com.example.uts_barangku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.uts_barangku.data.local.AppDatabase
import com.example.uts_barangku.data.local.SettingsDataStore
import com.example.uts_barangku.data.repository.BukuRepository
import com.example.uts_barangku.ui.BukuViewModel
import com.example.uts_barangku.ui.BukuViewModelFactory
import com.example.uts_barangku.ui.navigation.AppNavigation
import com.example.uts_barangku.ui.theme.UTS_BarangkuTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Susun lapisan data: Room + DataStore -> Repository -> ViewModel
        val database = AppDatabase.getDatabase(applicationContext)
        val settingsDataStore = SettingsDataStore(applicationContext)
        val repository = BukuRepository(database.bukuDao(), settingsDataStore)
        val factory = BukuViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, factory)[BukuViewModel::class.java]

        setContent {
            UTS_BarangkuTheme {
                AppNavigation(viewModel = viewModel)
            }
        }
    }
}
