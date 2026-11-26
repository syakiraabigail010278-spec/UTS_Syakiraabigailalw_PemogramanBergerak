# 📚 Daftar Buku

Aplikasi Android sederhana untuk menyimpan daftar buku yang dimiliki atau ingin dibaca.
Pengguna dapat mencatat identitas buku dan menandai apakah buku tersebut sudah selesai dibaca.

Dibuat dengan **Kotlin + Jetpack Compose** sebagai tugas UTS Pemrograman Mobile.

---

## ✨ Fitur

- **Daftar Buku** — menampilkan semua buku beserta status bacaan, jumlah total buku, dan jumlah buku yang sudah dibaca.
- **Tambah Buku** — form untuk mengisi Judul, Penulis, dan Kategori. Judul wajib diisi (ada validasi).
- **Detail Buku** — menampilkan informasi lengkap satu buku, dengan aksi:
  - Tandai **Sudah dibaca / Belum dibaca**
  - **Ubah** data buku
  - **Hapus** buku (dengan dialog konfirmasi)
- **Pengaturan: Mode tampilan ringkas** — daftar hanya menampilkan judul dan status.
  Pengaturan ini disimpan, sehingga tetap aktif setelah aplikasi ditutup lalu dibuka lagi.

## 🗂️ Data yang Dikelola

| Field         | Tipe    | Keterangan                                   |
|---------------|---------|----------------------------------------------|
| `id`          | Long    | Kunci utama, dibuat otomatis                 |
| `judul`       | String  | Wajib diisi                                  |
| `penulis`     | String  | Nama penulis                                 |
| `kategori`    | String  | Contoh: Novel, Teknologi, Biografi           |
| `sudahDibaca` | Boolean | `false` = Belum dibaca, `true` = Sudah dibaca |

## 🛠️ Teknologi

| Kebutuhan                 | Library                                     |
|---------------------------|---------------------------------------------|
| UI                        | Jetpack Compose + Material 3                |
| Penyimpanan data buku     | Room 3 (dengan KSP & SQLite Bundled Driver) |
| Penyimpanan pengaturan    | Preferences DataStore                       |
| Perpindahan layar         | Navigation Compose                          |
| State management          | ViewModel + StateFlow                       |

Arsitektur yang digunakan: **UI (Compose) → ViewModel → Repository → Room / DataStore**

## 📁 Struktur Project

```
app/src/main/java/com/example/uts_barangku/
├── MainActivity.kt                  # Menyusun Database, DataStore, Repository, ViewModel
├── model/
│   └── Buku.kt                      # Model data untuk UI
├── data/
│   ├── local/
│   │   ├── BukuEntity.kt            # Tabel "buku" di Room
│   │   ├── BukuDao.kt               # Query CRUD
│   │   ├── AppDatabase.kt           # Database Room (singleton)
│   │   └── SettingsDataStore.kt     # Penyimpanan Mode ringkas
│   └── repository/
│       └── BukuRepository.kt        # Satu pintu akses data
└── ui/
    ├── BukuUiState.kt               # State layar Daftar/Detail & Form
    ├── BukuViewModel.kt             # Logika aplikasi + validasi
    ├── navigation/
    │   └── AppNavigation.kt         # Rute antar layar
    └── screen/
        ├── DaftarBukuScreen.kt      # Layar Daftar Buku
        ├── DetailBukuScreen.kt      # Layar Detail Buku
        ├── FormBukuScreen.kt        # Layar Tambah / Ubah Buku
        ├── PengaturanScreen.kt      # Layar Pengaturan
        └── Komponen.kt              # Komponen bersama (label status)
```

## 🔄 Alur Penggunaan

1. Buka aplikasi → tampil layar **Daftar Buku** beserta status bacaan.
2. Tekan **+ Tambah** → isi Judul, Penulis, dan Kategori → **Simpan**.
3. Ketuk salah satu buku → masuk ke layar **Detail Buku**.
4. Di Detail, tandai **Sudah/Belum dibaca**, **Ubah Data**, atau **Hapus Buku**.
5. Buka **⚙️ Pengaturan** → aktifkan **Mode tampilan ringkas**.
   Tutup aplikasi lalu buka lagi — mode ringkas masih aktif.

## ▶️ Cara Menjalankan

1. Clone repository ini.
2. Buka folder project di **Android Studio**.
3. Tunggu proses **Gradle Sync** selesai.
4. Jalankan di emulator atau HP Android (minimal Android 7.0 / API 24) dengan tombol **Run ▶**.

## 🤖 Deklarasi Penggunaan AI

Dalam pengerjaan proyek ini, saya menggunakan AI (Claude) sebagai asisten pemrograman.

**Peran saya:**
- Menganalisis soal UTS dan menentukan kebutuhan aplikasi (data, skenario bisnis, ketentuan Kotlin + Jetpack Compose).
- Menjadikan project saya sebelumnya (BarangKu: Room, DataStore, Navigation, ViewModel) sebagai acuan arsitektur dan pola kode.
- Mengatur pembagian commit, menyiapkan repository GitHub, serta meninjau dan menguji aplikasi.

**Bantuan AI:**
- Menyesuaikan pola kode dari project BarangKu menjadi aplikasi Daftar Buku.
- Membantu mengatasi error build (kompatibilitas KSP dengan AGP 9).
- Membantu menyusun dokumentasi README.

Seluruh kode telah saya pelajari dan pahami, dan saya bertanggung jawab penuh atas isi proyek ini.

---

👩‍💻 **Syakira Abigail Al Wahaby**
