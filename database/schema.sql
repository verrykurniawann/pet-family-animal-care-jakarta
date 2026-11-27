-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `java_user_database`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `data_hewan_peliharaan`
--

CREATE TABLE `data_hewan_peliharaan` (
  `id_hewan` int(127) NOT NULL,
  `nama_hewan` varchar(127) NOT NULL,
  `jenis_hewan` varchar(127) NOT NULL,
  `id_pemilik` int(127) NOT NULL,
  `ras` varchar(127) NOT NULL,
  `usia` varchar(127) NOT NULL,
  `jenis_kelamin` varchar(127) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `db_dokter`
--

CREATE TABLE `db_dokter` (
  `id_dokter` int(127) NOT NULL,
  `nama_dokter` varchar(127) NOT NULL,
  `spesialis` varchar(127) NOT NULL,
  `no_telepon` varchar(127) NOT NULL,
  `jadwal_praktik` varchar(127) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `db_karyawan`
--

CREATE TABLE `db_karyawan` (
  `id_karyawan` int(127) NOT NULL,
  `nama_karyawan` varchar(127) NOT NULL,
  `jabatan` varchar(127) NOT NULL,
  `no_telepon` varchar(127) NOT NULL,
  `email` varchar(127) NOT NULL,
  `status` varchar(127) NOT NULL,
  `alamat` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `db_layanan`
--

CREATE TABLE `db_layanan` (
  `id_layanan` int(127) NOT NULL,
  `nama_layanan` varchar(127) NOT NULL,
  `detail_layanan` varchar(127) NOT NULL,
  `harga` int(127) NOT NULL,
  `keterangan` varchar(127) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `db_pemilik`
--

CREATE TABLE `db_pemilik` (
  `id_pemilik` int(127) NOT NULL,
  `nama_pemilik` varchar(127) NOT NULL,
  `alamat` varchar(127) NOT NULL,
  `no_telepon` varchar(127) NOT NULL,
  `email` varchar(127) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `db_presensi`
--

CREATE TABLE `db_presensi` (
  `tanggal` date NOT NULL,
  `profesi` enum('Dokter','Karyawan') NOT NULL,
  `nama_dokter` varchar(127) NOT NULL,
  `nama_karyawan` varchar(127) NOT NULL,
  `presensi` varchar(127) NOT NULL,
  `keterangan` varchar(127) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `db_transaksi_medis`
--

CREATE TABLE `db_transaksi_medis` (
  `id_transaksi` int(127) NOT NULL,
  `nama_pemilik` varchar(127) NOT NULL,
  `nama_hewan` varchar(127) NOT NULL,
  `nama_dokter` varchar(127) NOT NULL,
  `detail_layanan` varchar(127) NOT NULL,
  `harga` int(200) NOT NULL,
  `harga_kamar` int(200) NOT NULL,
  `jumlah_hari` int(127) NOT NULL,
  `total_harga` int(200) NOT NULL,
  `diagnosa` varchar(127) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `db_transaksi_pembayaran`
--

CREATE TABLE `db_transaksi_pembayaran` (
  `no_pembayaran` int(127) NOT NULL,
  `id_transaksi` int(127) NOT NULL,
  `nama_pemilik` varchar(127) NOT NULL,
  `nama_hewan` varchar(127) NOT NULL,
  `nama_dokter` varchar(127) NOT NULL,
  `detail_layanan` varchar(127) NOT NULL,
  `diagnosa` varchar(200) NOT NULL,
  `tanggal` date NOT NULL,
  `harga` int(127) NOT NULL,
  `harga_kamar` int(200) NOT NULL,
  `jumlah_hari` int(127) NOT NULL,
  `metode_pembayaran` varchar(127) NOT NULL,
  `total_bayar` int(200) NOT NULL,
  `bayar` int(200) NOT NULL,
  `kembalian` int(200) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `user`
--

CREATE TABLE `user` (
  `full_name` varchar(127) NOT NULL,
  `email` varchar(127) NOT NULL,
  `password` varchar(127) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `data_hewan_peliharaan`
--
ALTER TABLE `data_hewan_peliharaan`
  ADD PRIMARY KEY (`id_hewan`);

--
-- Indeks untuk tabel `db_dokter`
--
ALTER TABLE `db_dokter`
  ADD PRIMARY KEY (`id_dokter`);

--
-- Indeks untuk tabel `db_karyawan`
--
ALTER TABLE `db_karyawan`
  ADD PRIMARY KEY (`id_karyawan`);

--
-- Indeks untuk tabel `db_layanan`
--
ALTER TABLE `db_layanan`
  ADD PRIMARY KEY (`id_layanan`);

--
-- Indeks untuk tabel `db_pemilik`
--
ALTER TABLE `db_pemilik`
  ADD PRIMARY KEY (`id_pemilik`);

--
-- Indeks untuk tabel `db_transaksi_medis`
--
ALTER TABLE `db_transaksi_medis`
  ADD PRIMARY KEY (`id_transaksi`);

--
-- Indeks untuk tabel `db_transaksi_pembayaran`
--
ALTER TABLE `db_transaksi_pembayaran`
  ADD PRIMARY KEY (`no_pembayaran`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `data_hewan_peliharaan`
--
ALTER TABLE `data_hewan_peliharaan`
  MODIFY `id_hewan` int(127) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT untuk tabel `db_dokter`
--
ALTER TABLE `db_dokter`
  MODIFY `id_dokter` int(127) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT untuk tabel `db_karyawan`
--
ALTER TABLE `db_karyawan`
  MODIFY `id_karyawan` int(127) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT untuk tabel `db_layanan`
--
ALTER TABLE `db_layanan`
  MODIFY `id_layanan` int(127) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT untuk tabel `db_pemilik`
--
ALTER TABLE `db_pemilik`
  MODIFY `id_pemilik` int(127) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT untuk tabel `db_transaksi_medis`
--
ALTER TABLE `db_transaksi_medis`
  MODIFY `id_transaksi` int(127) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT untuk tabel `db_transaksi_pembayaran`
--
ALTER TABLE `db_transaksi_pembayaran`
  MODIFY `no_pembayaran` int(127) NOT NULL AUTO_INCREMENT;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
