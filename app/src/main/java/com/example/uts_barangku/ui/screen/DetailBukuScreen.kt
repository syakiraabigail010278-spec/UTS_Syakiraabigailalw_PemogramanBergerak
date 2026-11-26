package com.example.uts_barangku.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.uts_barangku.model.Buku

// LAYAR 2: Detail Buku
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailBukuScreen(
    buku: Buku?,
    onKembali: () -> Unit,
    onUbahStatus: (Buku) -> Unit,
    onEdit: (Long) -> Unit,
    onHapus: (Buku) -> Unit
) {
    // State lokal untuk menampilkan dialog konfirmasi hapus
    var tampilkanDialogHapus by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail Buku") },
                navigationIcon = {
                    TextButton(onClick = onKembali) { Text("← Kembali") }
                }
            )
        }
    ) { padding ->
        if (buku == null) {
            Box(modifier = Modifier.padding(padding).padding(16.dp)) {
                Text("Buku tidak ditemukan.")
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(buku.judul, style = MaterialTheme.typography.headlineSmall)
            InfoBaris("Penulis", buku.penulis.ifBlank { "-" })
            InfoBaris("Kategori", buku.kategori.ifBlank { "-" })
            Text("Status bacaan", style = MaterialTheme.typography.labelMedium)
            StatusBacaLabel(buku.sudahDibaca)

            HorizontalDivider()

            // Tombol ubah status Sudah dibaca <-> Belum dibaca
            Button(onClick = { onUbahStatus(buku) }, modifier = Modifier.fillMaxWidth()) {
                Text(if (buku.sudahDibaca) "Tandai Belum Dibaca" else "Tandai Sudah Dibaca")
            }
            OutlinedButton(onClick = { onEdit(buku.id) }, modifier = Modifier.fillMaxWidth()) {
                Text("✏️ Ubah Data")
            }
            OutlinedButton(
                onClick = { tampilkanDialogHapus = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
            ) {
                Text("🗑️ Hapus Buku")
            }
        }

        if (tampilkanDialogHapus) {
            AlertDialog(
                onDismissRequest = { tampilkanDialogHapus = false },
                title = { Text("Hapus buku?") },
                text = { Text("\"${buku.judul}\" akan dihapus permanen.") },
                confirmButton = {
                    TextButton(onClick = {
                        tampilkanDialogHapus = false
                        onHapus(buku)
                    }) { Text("Hapus") }
                },
                dismissButton = {
                    TextButton(onClick = { tampilkanDialogHapus = false }) { Text("Batal") }
                }
            )
        }
    }
}

@Composable
private fun InfoBaris(label: String, nilai: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium)
        Text(nilai, style = MaterialTheme.typography.bodyLarge)
    }
}
