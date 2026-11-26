package com.example.uts_barangku.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.uts_barangku.ui.FormUiState

// Pilihan kategori cepat (user tetap bisa mengetik kategori lain)
private val contohKategori = listOf("Novel", "Teknologi", "Biografi")

// LAYAR 3: Form Tambah / Ubah Buku
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FormBukuScreen(
    formState: FormUiState,
    onJudulChange: (String) -> Unit,
    onPenulisChange: (String) -> Unit,
    onKategoriChange: (String) -> Unit,
    onSimpan: () -> Unit,
    onBatal: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (formState.isModeEdit) "Ubah Buku" else "Tambah Buku") },
                navigationIcon = {
                    TextButton(onClick = onBatal) { Text("← Batal") }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = formState.judul,
                onValueChange = onJudulChange,
                label = { Text("Judul *") },
                isError = formState.errorJudul != null,
                supportingText = {
                    // PESAN VALIDASI
                    formState.errorJudul?.let { Text(it) }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = formState.penulis,
                onValueChange = onPenulisChange,
                label = { Text("Penulis") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = formState.kategori,
                onValueChange = onKategoriChange,
                label = { Text("Kategori") },
                placeholder = { Text("contoh: Novel, Teknologi, Biografi") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                contohKategori.forEach { k ->
                    FilterChip(
                        selected = formState.kategori.equals(k, ignoreCase = true),
                        onClick = { onKategoriChange(k) },
                        label = { Text(k) }
                    )
                }
            }
            Button(onClick = onSimpan, modifier = Modifier.fillMaxWidth()) {
                Text("💾 Simpan")
            }
        }
    }
}
