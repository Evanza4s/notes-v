# TodoFirebase App 📝

Aplikasi Android To-Do List interaktif yang dibangun menggunakan **Kotlin** dan **Jetpack Compose**, terintegrasi dengan **Firebase Authentication** dan **Firebase Realtime Database**.

---

## 🎓 Identitas Mahasiswa (Ujian Akhir Semester)
- **Nama**: Evanza Agusta Setiawan
- **NIM**: 250655001
- **Mata Kuliah**: Mobile Programming

---

## ✨ Fitur Utama
1. **Autentikasi Pengguna**: Register dan Login menggunakan Firebase Authentication. Masing-masing pengguna memiliki data tugasnya sendiri dengan aman.
2. **Operasi CRUD Realtime**:
   - Tambah tugas baru (Judul, Deskripsi, Prioritas, dan Tenggat Waktu).
   - Menampilkan daftar tugas secara instan.
   - Mengedit detail tugas.
   - Menghapus tugas dengan gestur *Swipe to Dismiss* (Geser untuk hapus).
   - Menandai tugas telah selesai (*Checklist*).
3. **Navigasi Dinamis**: Berpindah antar halaman (Splash, Login, Home, Add/Edit, dan Detail) menggunakan Compose Navigation.
4. **Desain Modern**: Antarmuka berbasis *Dark Glassmorphism* yang elegan dan responsif.
5. **Notifikasi Pengingat (Alarm)**: Pengingat tugas lokal menggunakan `AlarmManager` yang otomatis berbunyi **1 jam sebelum tenggat waktu** (*Due Date*) yang telah ditentukan. Mendukung Android 13/14+ (`USE_EXACT_ALARM`).
6. **Dukungan Luring (*Offline-First*)**: Firebase akan menyimpan perubahan secara lokal bila internet terputus dan melakukan sinkronisasi otomatis ke *server* saat kembali *online*.

---

## 🛠️ Cara Menjalankan & Menguji Aplikasi (Testing Guide)

### Persiapan (Prerequisites)
1. Buka proyek ini menggunakan **Android Studio** versi terbaru (disarankan Ladybug atau Koala).
2. Tunggu proses **Gradle Sync** selesai sepenuhnya.
3. Pastikan komputer/laptop terhubung dengan koneksi internet yang stabil.
4. Siapkan Emulator Android (minimal API 24, disarankan API 33+) atau *smartphone* fisik Anda (menggunakan kabel data / *wireless debugging*).

### Menjalankan Aplikasi
1. Klik tombol **Run 'app'** (ikon panah hijau ▶️) pada panel atas Android Studio.
2. Tunggu hingga proses *build* selesai dan aplikasi otomatis terbuka di perangkat Anda.

### Skenario Pengujian (Testing Scenarios)

#### 1. Uji Registrasi & Login
- Saat aplikasi terbuka (setelah SplashScreen), layar Login akan muncul.
- Klik teks **"Belum punya akun? Daftar di sini"**.
- Masukkan Nama Depan, Nama Belakang, Email, Password, dan Konfirmasi Password.
- Klik **"Daftar"**. Jika berhasil, aplikasi akan memberi peringatan berhasil dan mengarahkan Anda kembali ke halaman Login.
- Masukkan Email dan Password yang baru didaftarkan, lalu klik **"Login"**.

#### 2. Uji Tampilan Utama (Home Screen) & Pencarian
- Anda akan melihat halaman "Home" dengan nama Anda tertulis di atas.
- Klik tombol **"+" (Floating Action Button)** di sudut kanan bawah untuk membuat tugas baru.

#### 3. Uji Pembuatan Tugas (Create) & Notifikasi Alarm
- Di halaman "Tambah Tugas", isi **Judul** dan **Deskripsi**.
- Pilih **Prioritas** (Low, Medium, High).
- Klik tombol **Tenggat Waktu** (TimePicker).
  - Pilih tanggal hari ini.
  - Atur jam menjadi **tepat 1 jam dan 2 menit** dari waktu sekarang. (Karena alarm diset berbunyi 1 jam *sebelum* tenggat waktu, maka Anda hanya perlu menunggu selama 2 menit).
- Klik **"Simpan Tugas"**.
- Tutup aplikasi atau kembalikan HP ke layar utama (*Home*). 
- Tunggu sekitar 2 menit, **Notifikasi Alarm** akan muncul bertuliskan "Tenggang Waktu Hampir Tiba!".

#### 4. Uji Fitur Baca (Read) & Detail Tugas
- Kembali ke halaman utama aplikasi.
- Klik/Sentuh pada salah satu area kartu tugas Anda (bukan pada kotak centang/checkbox).
- Layar akan berpindah dengan mulus ke **Detail Tugas** yang menampilkan seluruh informasi tugas secara lengkap.
- Klik ikon "Kembali" (panah kiri) di atas.

#### 5. Uji Fitur *Update* (Edit) & *Checklist*
- Centang kotak di sebelah kiri judul tugas pada kartu. Judul akan seketika tercoret (*Strikethrough*) yang menandakan tugas tersebut sudah selesai.
- Klik kartu untuk masuk ke layar Detail.
- Di sudut kanan bawah layar Detail, tekan tombol pensil (Edit).
- Ubah deskripsi atau prioritas tugas Anda, lalu tekan Simpan.
- Perubahan akan langsung terlihat pada layar Home.

#### 6. Uji Fitur Hapus (Delete)
- Di layar Home, geser (*Swipe*) kartu tugas Anda dari **kiri ke kanan** atau **kanan ke kiri**.
- Latar belakang berwarna merah dengan ikon Tempat Sampah akan muncul.
- Lepaskan jari Anda, dan tugas tersebut akan terhapus. (Atau Anda juga bisa menekan ikon tempat sampah di dalam kartu).

---

## 📦 Struktur Teknologi (Tech Stack)
- **Bahasa**: Kotlin 2.0.21
- **UI Toolkit**: Jetpack Compose (Material 3)
- **Arsitektur**: MVVM (Model-View-ViewModel) + Repository Pattern
- **Backend/Database**: Google Firebase (Auth & Realtime Database)
- **Dependency Management**: Gradle Version Catalogs (TOML)
