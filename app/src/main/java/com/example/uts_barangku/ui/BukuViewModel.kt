package com.example.uts_barangku.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.uts_barangku.data.repository.BukuRepository
import com.example.uts_barangku.model.Buku
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BukuViewModel(private val repository: BukuRepository) : ViewModel() {

    // ===== State Daftar & Detail =====
    // Gabungan data Room (daftar buku) + DataStore (mode ringkas)
    val uiState: StateFlow<BukuUiState> = combine(
        repository.semuaBuku,
        repository.modeRingkas
    ) { daftar, ringkas ->
        BukuUiState(daftarBuku = daftar, modeRingkas = ringkas, isLoading = false)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = BukuUiState(isLoading = true)
    )

    // ===== State Form =====
    private val _formState = MutableStateFlow(FormUiState())
    val formState: StateFlow<FormUiState> = _formState.asStateFlow()

    // ===== Event dari Form =====
    fun siapkanFormTambah() {
        _formState.value = FormUiState()
    }

    fun siapkanFormEdit(id: Long) {
        viewModelScope.launch {
            val buku = repository.getBukuById(id) ?: return@launch
            _formState.value = FormUiState(
                idEdit = buku.id,
                judul = buku.judul,
                penulis = buku.penulis,
                kategori = buku.kategori,
                sudahDibaca = buku.sudahDibaca
            )
        }
    }

    fun onJudulChange(nilai: String) {
        // Saat user mengetik, pesan error dihapus
        _formState.update { it.copy(judul = nilai, errorJudul = null) }
    }

    fun onPenulisChange(nilai: String) {
        _formState.update { it.copy(penulis = nilai) }
    }

    fun onKategoriChange(nilai: String) {
        _formState.update { it.copy(kategori = nilai) }
    }

    // Validasi + simpan. Mengembalikan true kalau berhasil disimpan.
    fun simpanBuku(): Boolean {
        val form = _formState.value

        // VALIDASI: judul wajib diisi
        if (form.judul.isBlank()) {
            _formState.update { it.copy(errorJudul = "Judul buku wajib diisi") }
            return false
        }

        val buku = Buku(
            id = form.idEdit ?: 0,
            judul = form.judul.trim(),
            penulis = form.penulis.trim(),
            kategori = form.kategori.trim(),
            sudahDibaca = form.sudahDibaca   // buku baru otomatis "Belum dibaca"
        )

        viewModelScope.launch {
            if (form.isModeEdit) repository.ubahBuku(buku)
            else repository.tambahBuku(buku)
        }
        return true
    }

    // ===== Event dari Detail =====
    fun ubahStatusBaca(buku: Buku) {
        viewModelScope.launch {
            repository.ubahBuku(buku.copy(sudahDibaca = !buku.sudahDibaca))
        }
    }

    fun hapusBuku(buku: Buku) {
        viewModelScope.launch {
            repository.hapusBuku(buku)
        }
    }

    // ===== Event dari Pengaturan (DataStore) =====
    fun setModeRingkas(aktif: Boolean) {
        viewModelScope.launch {
            repository.setModeRingkas(aktif)
        }
    }
}

// Factory: cara membuat ViewModel yang butuh parameter (repository)
class BukuViewModelFactory(private val repository: BukuRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BukuViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BukuViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
