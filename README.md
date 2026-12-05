# MLBB Advance Server Account Manager

Aplikasi Android sederhana untuk mengelola daftar akun dan mencatat progres pendaftaran. Dibuat sebagai dashboard pendamping; bukan aplikasi resmi Moonton atau Mobile Legends.

## Fitur
- Generate nickname acak.
- Tambah, ubah status, dan hapus catatan akun.
- Simpan data lokal pada perangkat menggunakan browser storage.
- Ekspor daftar ke CSV.
- Tombol untuk membuka Mobile Legends jika terpasang.

## Batasan
- Tidak membuat akun Moonton secara otomatis.
- Tidak mengotomatisasi formulir registrasi atau berinteraksi dengan server Moonton.
- OTP dan CAPTCHA harus diselesaikan sendiri pada kanal resmi.
- Jangan masukkan kata sandi, OTP, atau data pemulihan ke dalam catatan aplikasi.
- Data tersimpan lokal pada perangkat dan dapat hilang jika data aplikasi dihapus. Gunakan ekspor CSV untuk cadangan.

## Cara membuat APK melalui GitHub

1. Buat repository baru di GitHub, misalnya `mlbb-advance-server-manager`.
2. Ekstrak ZIP project ini.
3. Unggah seluruh isi folder project ke repository (pastikan `.github/workflows/build-apk.yml` ikut terunggah).
4. Buka tab **Actions** pada repository dan aktifkan Actions jika diminta.
5. Workflow akan berjalan otomatis setelah push ke branch `main`. Kamu juga bisa memilih **Build Android APK** lalu **Run workflow**.
6. Setelah selesai, buka hasil workflow dan unduh artifact bernama `mlbb-account-manager-debug-apk`.
7. Ekstrak artifact, lalu instal `app-debug.apk` di perangkat Android.

## Build lokal
Memerlukan JDK 17, Android SDK API 35, dan Gradle 8.9:

```bash
gradle assembleDebug
```

APK debug akan berada di:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Package
`com.ferdy.mlbbmanager`

Untuk distribusi publik, buat signing key sendiri dan konfigurasi signing release. Jangan unggah keystore atau password signing ke repository.
