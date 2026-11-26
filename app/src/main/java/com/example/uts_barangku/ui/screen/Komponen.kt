package com.example.uts_barangku.ui.screen

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight

// Label status bacaan yang dipakai di layar Daftar dan Detail
@Composable
fun StatusBacaLabel(sudahDibaca: Boolean, modifier: Modifier = Modifier) {
    Text(
        text = if (sudahDibaca) "✅ Sudah dibaca" else "📖 Belum dibaca",
        color = if (sudahDibaca) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.tertiary,
        fontWeight = FontWeight.SemiBold,
        style = MaterialTheme.typography.bodyMedium,
        modifier = modifier
    )
}
