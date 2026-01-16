# ⏱️ Aplikasi Stopwatch & Timer Mahasiswa

Aplikasi produktivitas yang dirancang khusus untuk mahasiswa guna meningkatkan fokus belajar menggunakan teknik Pomodoro dan pemantauan waktu yang presisi.

## 🚀 Fitur Utama

- **Stopwatch Presisi Milidetik**: Pantau waktu kegiatan Anda dengan akurasi tinggi hingga milidetik.
- **Timer Belajar (Pomodoro)**: Mode fokus 25 menit untuk membantu manajemen waktu belajar yang efektif.
- **Statistik Waktu Belajar Harian**: Pantau kemajuan Anda dengan statistik total waktu belajar setiap hari.
- **Notifikasi Pintar**: Mendapatkan pemberitahuan otomatis saat sesi timer Pomodoro Anda berakhir.
- **Riwayat Penggunaan Waktu**: Daftar riwayat lengkap sesi belajar yang tersimpan secara lokal di database.
- **Mode Hemat Baterai**: Mengurangi pembaruan UI (refresh rate) untuk memperpanjang masa pakai baterai saat penggunaan jangka panjang.

## 🛠️ Teknologi & Library

Proyek ini dibangun menggunakan Java dan beberapa library pihak ketiga (Third-party) untuk pengalaman pengguna yang maksimal:

- **Database**: SQLite (DatabaseHelper & DAO Pattern)
- **UI & Animasi**: 
  - [Lottie](https://github.com/airbnb/lottie-android) - Animasi interaktif.
  - [CircularProgressBar](https://github.com/lopspower/CircularProgressBar) - Visualisasi timer melingkar.
  - [Toasty](https://github.com/GrenderG/Toasty) - Notifikasi toast yang dipercantik.
- **Grafik & Statistik**:
  - [MPAndroidChart](https://github.com/PhilJay/MPAndroidChart) - Visualisasi data statistik belajar.
- **Utility**:
  - [Timber](https://github.com/JakeWharton/timber) - Logging yang efisien.
  - [EventBus](https://github.com/greenrobot/EventBus) - Komunikasi antar komponen yang ringan.
  - [Glide](https://github.com/bumptech/glide) - Manajemen pemrosesan gambar.

## 📦 Instalasi

1. Clone repositori ini:
   ```bash
   git clone https://github.com/username/StopWatchApps.git
   ```
2. Buka proyek di **Android Studio**.
3. Pastikan repositori **JitPack** sudah terkonfigurasi di `settings.gradle.kts`:
   ```kotlin
   dependencyResolutionManagement {
       repositories {
           google()
           mavenCentral()
           maven { url = uri("https://jitpack.io") }
       }
   }
   ```
4. Lakukan **Gradle Sync** dan jalankan aplikasi di Emulator atau Perangkat Fisik.

## 🎨 Tampilan UI
Aplikasi menggunakan tema modern dengan palet warna:
- **Primary**: Blue (#1976D2)
- **Timer**: Green (#388E3C)
- **Accent**: Red (#D32F2F)

---
*Dibuat untuk membantu Mahasiswa menjadi lebih produktif.*
