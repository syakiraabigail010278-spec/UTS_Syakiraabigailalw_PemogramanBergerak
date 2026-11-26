package com.example.uts_barangku.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.uts_barangku.ui.BukuViewModel
import com.example.uts_barangku.ui.screen.DaftarBukuScreen
import com.example.uts_barangku.ui.screen.DetailBukuScreen
import com.example.uts_barangku.ui.screen.FormBukuScreen
import com.example.uts_barangku.ui.screen.PengaturanScreen

// Daftar alamat (route) setiap layar
object Rute {
    const val DAFTAR = "daftar"
    const val DETAIL = "detail/{bukuId}"
    const val FORM = "form?bukuId={bukuId}"
    const val PENGATURAN = "pengaturan"

    fun detail(id: Long) = "detail/$id"
    fun form(id: Long = -1L) = "form?bukuId=$id"   // -1 = tambah baru
}

@Composable
fun AppNavigation(viewModel: BukuViewModel) {
    val navController = rememberNavController()

    // Compose MENGAMATI state dari ViewModel
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val formState by viewModel.formState.collectAsStateWithLifecycle()

    NavHost(navController = navController, startDestination = Rute.DAFTAR) {

        // ===== Layar Daftar Buku =====
        composable(Rute.DAFTAR) {
            DaftarBukuScreen(
                uiState = uiState,
                onTambahClick = { navController.navigate(Rute.form()) },
                onBukuClick = { id -> navController.navigate(Rute.detail(id)) },
                onPengaturanClick = { navController.navigate(Rute.PENGATURAN) }
            )
        }

        // ===== Layar Detail Buku (menerima argumen bukuId) =====
        composable(
            route = Rute.DETAIL,
            arguments = listOf(navArgument("bukuId") { type = NavType.LongType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getLong("bukuId") ?: -1L
            val buku = uiState.daftarBuku.find { it.id == id }

            DetailBukuScreen(
                buku = buku,
                onKembali = { navController.popBackStack() },
                onUbahStatus = viewModel::ubahStatusBaca,
                onEdit = { bukuId -> navController.navigate(Rute.form(bukuId)) },
                onHapus = { b ->
                    viewModel.hapusBuku(b)
                    navController.popBackStack()   // kembali ke Daftar
                }
            )
        }

        // ===== Layar Form (Tambah kalau id = -1, Ubah kalau id ada) =====
        composable(
            route = Rute.FORM,
            arguments = listOf(navArgument("bukuId") {
                type = NavType.LongType
                defaultValue = -1L
            })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getLong("bukuId") ?: -1L

            // Dijalankan sekali saat layar Form dibuka
            LaunchedEffect(id) {
                if (id == -1L) viewModel.siapkanFormTambah() else viewModel.siapkanFormEdit(id)
            }

            FormBukuScreen(
                formState = formState,
                onJudulChange = viewModel::onJudulChange,
                onPenulisChange = viewModel::onPenulisChange,
                onKategoriChange = viewModel::onKategoriChange,
                onSimpan = {
                    // Kalau validasi lolos, kembali ke layar sebelumnya
                    if (viewModel.simpanBuku()) navController.popBackStack()
                },
                onBatal = { navController.popBackStack() }
            )
        }

        // ===== Layar Pengaturan =====
        composable(Rute.PENGATURAN) {
            PengaturanScreen(
                modeRingkas = uiState.modeRingkas,
                onModeRingkasChange = viewModel::setModeRingkas,
                onKembali = { navController.popBackStack() }
            )
        }
    }
}
