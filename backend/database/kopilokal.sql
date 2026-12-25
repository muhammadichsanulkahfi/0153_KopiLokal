CREATE DATABASE IF NOT EXISTS kopilokal;
USE kopilokal;

-- Tabel user sudah dibuat sebelumnya melalui phpMyAdmin.
-- Perintah ini menjaga agar file SQL juga dapat digunakan pada database baru.
CREATE TABLE IF NOT EXISTS `user` (
  id INT(11) NOT NULL AUTO_INCREMENT,
  nama VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL,
  password_hash VARCHAR(255) NOT NULL,
  role VARCHAR(20) NOT NULL DEFAULT 'pelanggan',
  refresh_token_hash TEXT NULL,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uq_user_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS kategori (
  id INT(11) NOT NULL AUTO_INCREMENT,
  nama_kategori VARCHAR(100) NOT NULL,
  deskripsi TEXT NULL,
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS coffee (
  id INT(11) NOT NULL AUTO_INCREMENT,
  nama VARCHAR(100) NOT NULL,
  kategori_id INT(11) NOT NULL,
  harga DECIMAL(10,2) NOT NULL DEFAULT 0.00,
  deskripsi TEXT NULL,
  stok INT(11) NOT NULL DEFAULT 0,
  gambar VARCHAR(255) NULL,
  PRIMARY KEY (id),
  KEY idx_coffee_kategori (kategori_id),
  CONSTRAINT fk_coffee_kategori FOREIGN KEY (kategori_id) REFERENCES kategori(id)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS pesanan (
  id INT(11) NOT NULL AUTO_INCREMENT,
  user_id INT(11) NOT NULL,
  tanggal_pesanan TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  total_harga DECIMAL(12,2) NOT NULL DEFAULT 0.00,
  status VARCHAR(30) NOT NULL DEFAULT 'Menunggu',
  PRIMARY KEY (id),
  KEY idx_pesanan_user (user_id),
  CONSTRAINT fk_pesanan_user FOREIGN KEY (user_id) REFERENCES `user`(id)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS detail_pesanan (
  id INT(11) NOT NULL AUTO_INCREMENT,
  pesanan_id INT(11) NOT NULL,
  coffee_id INT(11) NOT NULL,
  jumlah INT(11) NOT NULL,
  harga_satuan DECIMAL(10,2) NOT NULL,
  subtotal DECIMAL(12,2) NOT NULL,
  PRIMARY KEY (id),
  KEY idx_detail_pesanan (pesanan_id),
  KEY idx_detail_coffee (coffee_id),
  CONSTRAINT fk_detail_pesanan FOREIGN KEY (pesanan_id) REFERENCES pesanan(id)
    ON UPDATE CASCADE ON DELETE CASCADE,
  CONSTRAINT fk_detail_coffee FOREIGN KEY (coffee_id) REFERENCES coffee(id)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS transaksi (
  id INT(11) NOT NULL AUTO_INCREMENT,
  pesanan_id INT(11) NOT NULL,
  metode_pembayaran VARCHAR(50) NOT NULL,
  tanggal_transaksi TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  status_pembayaran VARCHAR(30) NOT NULL DEFAULT 'Belum Dibayar',
  PRIMARY KEY (id),
  KEY idx_transaksi_pesanan (pesanan_id),
  CONSTRAINT fk_transaksi_pesanan FOREIGN KEY (pesanan_id) REFERENCES pesanan(id)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
