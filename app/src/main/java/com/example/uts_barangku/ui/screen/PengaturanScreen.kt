package com.example.uts_barangku.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// LAYAR 4: Pengaturan — Mode tampilan ringkas (disimpan di DataStore)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PengaturanScreen(
    modeRingkas: Boolean,
    onModeRingkasChange: (Boolean) -> Unit,
    onKembali: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pengaturan") },
                navigationIcon = {
                    TextButton(onClick = onKembali) { Text("← Kembali") }
                }
            )
        }
    ) { padding ->
        Card(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Mode tampilan ringkas", style = MaterialTheme.typography.bodyLarge)
                    Text(
                        if (modeRingkas) "ON — daftar hanya menampilkan judul & status bacaan"
                        else "OFF — daftar menampilkan judul, penulis, kategori & status",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Switch(checked = modeRingkas, onCheckedChange = onModeRingkasChange)
            }
        }
    }
}
