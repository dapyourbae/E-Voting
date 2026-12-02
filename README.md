# Pendataan Pemilih KPU

Aplikasi mobile Android (Kotlin) untuk petugas lapangan KPU dalam mendata keluarga yang memiliki hak pilih: data penduduk, titik lokasi rumah, dan foto bukti kunjungan.

## Fitur
- Menu utama: Informasi, Form Entri, Lihat Data, Keluar
- Form entri: NIK, nama, no. HP, jenis kelamin, tanggal, alamat
- Cek NIK: mendeteksi apakah data sudah pernah diisi
- Cek Lokasi (GPS) dengan Fused Location Provider
- Ambil foto bukti pendataan dengan kamera
- Lihat daftar data, detail data, dan hapus data
- Penyimpanan lokal SQLite menggunakan Room

## Teknologi
- Bahasa: Kotlin
- IDE: Android Studio
- Database: SQLite (Room)
- Lokasi: Google Play Services Location
- UI: XML Layout, ViewBinding, RecyclerView
- minSdk 24, targetSdk 34

## Struktur Project
```
app/src/main/java/com/kpu/pendataan/
├── MainActivity.kt
├── FormEntryActivity.kt
├── DataPemilihActivity.kt
├── DetailPemilihActivity.kt
├── InformasiActivity.kt
├── adapter/PemilihAdapter.kt
└── data/
    ├── Pemilih.kt        (Entity)
    ├── PemilihDao.kt     (DAO)
    └── AppDatabase.kt    (Database)
```

## Cara Menjalankan
1. Install Android Studio
2. Clone repository ini, lalu **Open** foldernya di Android Studio
3. Tunggu Gradle Sync selesai
4. Jalankan di emulator atau HP Android (tombol Run)

Catatan emulator: atur lokasi lewat Extended Controls > Location, lalu klik Send.

## Download APK
Setiap push ke branch `main` otomatis membangun APK lewat GitHub Actions.
Buka tab **Actions** > pilih run terbaru > bagian **Artifacts** > unduh `PendataanPemilih-debug-apk`.

## Alur Aplikasi
Menu > Form Entry > Cek NIK > isi data > Cek Lokasi > Ambil Foto > Submit > Lihat Data > Detail > Hapus
