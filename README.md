# CatatanKu (NotesFirebase) App 📝

Aplikasi Android Catatan (Notes) interaktif yang dibangun menggunakan **Kotlin** dan **Jetpack Compose**, terintegrasi dengan **Firebase Authentication** dan **Firebase Realtime Database**.

---

## 🎓 Identitas Mahasiswa (Ujian Akhir Semester)
- **Nama**: Evanza Agusta Setiawan
- **NIM**: 250655001
- **Mata Kuliah**: Mobile Programming

---

## ✨ Fitur Utama
1. **Autentikasi Pengguna**: Register dan Login menggunakan Firebase Authentication. Masing-masing pengguna memiliki data catatan pribadinya sendiri dengan aman.
2. **Operasi CRUD Realtime**:
   - Tambah catatan baru (Judul dan Isi Catatan).
   - Menampilkan daftar catatan secara instan dan mengurutkannya dari yang terbaru.
   - Mengedit isi catatan kapan saja.
   - Menghapus catatan dengan gestur *Swipe to Dismiss* (Geser untuk hapus).
3. **Pencarian Cepat**: Fitur *Search Bar* untuk mencari catatan berdasarkan judul atau isi.
4. **Navigasi Dinamis**: Berpindah antar halaman (Splash, Login, Home, Add/Edit, dan Detail) menggunakan Compose Navigation.
5. **Desain Modern**: Antarmuka berbasis *Dark Glassmorphism* yang elegan, bersih, dan responsif. Memudahkan fokus pada bacaan.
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
- Masukkan Nama, Email, dan Password.
- Klik **"Daftar"**.
- Masukkan Email dan Password yang baru didaftarkan, lalu klik **"Login"**.

#### 2. Uji Tampilan Utama (Home Screen) & Pencarian
- Anda akan melihat halaman "Home" dengan teks sambutan di atas.
- Ketik kata kunci pada **Search Bar** untuk menguji apakah daftar catatan otomatis tersaring dengan benar.
- Klik tombol **"+" (Floating Action Button)** di sudut kanan bawah untuk membuat catatan baru.

#### 3. Uji Pembuatan Catatan (Create)
- Di halaman "Buat Catatan", isi **Judul Catatan** dan **Isi Catatan**. Area teks cukup luas untuk paragraf yang panjang.
- Klik **"Simpan Catatan"**.
- Catatan Anda akan langsung muncul di halaman utama paling atas (diurutkan berdasarkan waktu terbaru).

#### 4. Uji Fitur Baca (Read) & Detail Catatan
- Kembali ke halaman utama aplikasi.
- Klik/Sentuh pada salah satu area kartu catatan Anda.
- Layar akan berpindah dengan mulus ke **Detail Catatan** yang menampilkan seluruh isi paragraf Anda dengan ukuran font yang nyaman dibaca.
- Di halaman detail, Anda bisa mengklik tombol pensil (FAB) untuk masuk ke mode edit, atau kembali dengan panah kiri atas.

#### 5. Uji Fitur Hapus (Delete)
- Di layar Home, geser (*Swipe*) kartu catatan Anda dari **kiri ke kanan** atau **kanan ke kiri**.
- Latar belakang berwarna merah dengan ikon Tempat Sampah akan muncul.
- Lepaskan jari Anda, dan catatan tersebut akan terhapus seketika.

---

## 📦 Struktur Teknologi (Tech Stack)
- **Bahasa**: Kotlin 2.0.21
- **UI Toolkit**: Jetpack Compose (Material 3)
- **Arsitektur**: MVVM (Model-View-ViewModel) + Repository Pattern
- **Backend/Database**: Google Firebase (Auth & Realtime Database)
- **Dependency Management**: Gradle Version Catalogs (TOML)
