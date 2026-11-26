package com.example.uts_barangku.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.uts_barangku.model.Buku
import com.example.uts_barangku.ui.BukuUiState

// LAYAR 1: Daftar Buku
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DaftarBukuScreen(
    uiState: BukuUiState,
    onTambahClick: () -> Unit,
    onBukuClick: (Long) -> Unit,
    onPengaturanClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("📚 Daftar Buku") },
                actions = {
                    TextButton(onClick = onPengaturanClick) { Text("⚙️ Pengaturan") }
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(onClick = onTambahClick) {
                Text("+ Tambah")
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                // KONDISI KOSONG
                uiState.isKosong -> {
                    Text(
                        text = "Belum ada buku.\nTekan tombol + Tambah untuk mencatat buku.",
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(24.dp)
                    )
                }
                else -> {
                    LazyColumn(
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 88.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item {
                            Text(
                                text = "Total: ${uiState.daftarBuku.size} buku • " +
                                        "${uiState.jumlahSudahDibaca} sudah dibaca" +
                                        if (uiState.modeRingkas) " • Mode ringkas" else "",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                        items(uiState.daftarBuku, key = { it.id }) { buku ->
                            if (uiState.modeRingkas) {
                                ItemBukuRingkas(buku, onClick = { onBukuClick(buku.id) })
                            } else {
                                ItemBukuLengkap(buku, onClick = { onBukuClick(buku.id) })
                            }
                        }
                    }
                }
            }
        }
    }
}

// Tampilan LENGKAP: judul, penulis, kategori, status bacaan
@Composable
private fun ItemBukuLengkap(buku: Buku, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(buku.judul, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text("✍️ Penulis: ${buku.penulis.ifBlank { "-" }}", style = MaterialTheme.typography.bodyMedium)
            Text("🏷️ Kategori: ${buku.kategori.ifBlank { "-" }}", style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(8.dp))
            StatusBacaLabel(buku.sudahDibaca)
        }
    }
}

// Tampilan RINGKAS: hanya judul + status dalam satu baris
@Composable
private fun ItemBukuRingkas(buku: Buku, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                buku.judul,
                style = MaterialTheme.typography.bodyLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
            )
            StatusBacaLabel(buku.sudahDibaca)
        }
    }
}
