# Pet Family Animal Care — Aplikasi Administrasi Layanan Medis Klinik Hewan

Aplikasi desktop berbasis Java Swing untuk membantu administrasi operasional klinik hewan Pet Family Animal Care.

> **Status proyek:** proyek akademik/final project. Sesuaikan bagian fitur, screenshot, dan instruksi menjalankan setelah pengujian ulang pada komputer lain.

## Gambaran Umum

Aplikasi ini dikembangkan menggunakan Java Swing dengan antarmuka yang dibuat melalui NetBeans GUI Builder. Aplikasi terhubung ke database MySQL/MariaDB untuk mengelola data operasional klinik.

## Fitur

Berdasarkan struktur source code yang tersedia, modul yang ada meliputi:
- Autentikasi pengguna (login dan registrasi)
- Dashboard/beranda
- Data pemilik hewan
- Data hewan peliharaan
- Data dokter
- Data karyawan
- Data layanan
- Presensi dokter dan karyawan
- Transaksi medis
- Transaksi pembayaran
- Laporan data dan transaksi (JasperReports)

**Catatan:** pastikan setiap modul benar-benar berjalan sebelum menyatakan fitur sebagai fitur final.

## Teknologi

- Java (project saat ini dikonfigurasi dengan source/target Java 23)
- Java Swing
- Apache NetBeans (project Ant)
- MySQL/MariaDB
- JDBC / MySQL Connector/J
- JasperReports

## Struktur Proyek

```text
.
├── src/
│   ├── Config/             # Koneksi database
│   ├── Icon/               # Aset antarmuka
│   ├── loginandsignup/     # Form dan modul aplikasi
│   └── swing/              # Komponen Swing kustom
├── database/
│   └── schema.sql          # Struktur tabel tanpa data pribadi
├── docs/
│   └── screenshots/        # Screenshot aplikasi (tambahkan sendiri)
├── .gitignore
├── README.md
├── build.xml
└── nbproject/
    ├── project.xml
    └── project.properties
```

## Database

1. Buat database lokal bernama `java_user_database`.
2. Import `database/schema.sql` melalui phpMyAdmin atau MySQL/MariaDB client.
3. Buat user database lokal khusus aplikasi dengan kata sandi dan hak akses minimum; jangan gunakan akun `root`.
4. Atur environment variable `PET_FAMILY_DB_URL`, `PET_FAMILY_DB_USER`, dan `PET_FAMILY_DB_PASSWORD` sebelum menjalankan aplikasi. Contoh URL lokal: `jdbc:mysql://localhost:3307/java_user_database`.
5. Jangan simpan nilai environment variable tersebut di source code atau commit ke Git.

`database/schema.sql` hanya berisi struktur tabel. File ini sengaja tidak menyertakan data pemilik, nomor telepon, email, akun, atau password dari dump pengembangan.

## Menjalankan Aplikasi

1. Install JDK yang sesuai dengan konfigurasi project dan Apache NetBeans.
2. Install MySQL atau MariaDB, lalu buat database seperti langkah di atas.
3. Buka folder project melalui **File → Open Project** di NetBeans.
4. Pastikan seluruh library eksternal yang dibutuhkan tersedia dan classpath pada `nbproject/project.properties` sudah mengarah ke lokasi yang benar.
5. Jalankan project melalui NetBeans.

> Project awal menggunakan sejumlah library eksternal dan referensi path Windows di `nbproject/project.properties`. Langkah setup library perlu disesuaikan sebelum project dapat dijalankan pada komputer lain. Instruksi ini belum mengklaim build bersih berhasil pada lingkungan baru.

## Keamanan dan Privasi

- Jangan commit dump database asli, kredensial, file konfigurasi lokal, atau data pribadi.
- Schema yang dibagikan hanya struktur tabel dan tidak berisi data contoh maupun data produksi.
- Gunakan data dummy/anonymized untuk demonstrasi.
- Jangan menyimpan password akun dalam bentuk plaintext pada aplikasi produksi.
- Jangan menaruh password database atau email di source code.

## Screenshot

Tambahkan screenshot yang tidak menampilkan data pribadi atau kredensial ke `docs/screenshots/`, lalu tampilkan di bagian ini.

## Pengembang

**Verry Kurniawan**  
Fresh Graduate Informatika — Universitas Indraprasta PGRI

---

Dibuat sebagai dokumentasi portofolio proyek akademik.
