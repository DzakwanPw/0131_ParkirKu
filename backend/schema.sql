-- =====================================================================
-- ParkirKu - Skema Database (MySQL)
-- 5 entitas: users, kendaraan, area_parkir, slot_parkir, reservasi
-- Tabel teknis: refresh_tokens (untuk refresh token JWT)
-- =====================================================================

CREATE DATABASE IF NOT EXISTS parkirku
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE parkirku;

-- ---------------------------------------------------------------------
-- 1. USERS
-- ---------------------------------------------------------------------
CREATE TABLE users (
  id          INT AUTO_INCREMENT PRIMARY KEY,
  nama        VARCHAR(100) NOT NULL,
  email       VARCHAR(100) NOT NULL UNIQUE,
  password    VARCHAR(255) NOT NULL,                 -- disimpan dalam bentuk hash (bcrypt), bukan teks asli
  role        ENUM('admin', 'mahasiswa') NOT NULL DEFAULT 'mahasiswa',
  dibuat_pada TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- ---------------------------------------------------------------------
-- 2. KENDARAAN (milik satu user)
-- ---------------------------------------------------------------------
CREATE TABLE kendaraan (
  id         INT AUTO_INCREMENT PRIMARY KEY,
  user_id    INT NOT NULL,
  plat_nomor VARCHAR(15) NOT NULL UNIQUE,
  jenis      ENUM('motor', 'mobil') NOT NULL,
  merek      VARCHAR(50),
  foto_path  VARCHAR(255),                           -- lokasi file foto di penyimpanan HP
  CONSTRAINT fk_kendaraan_user
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- ---------------------------------------------------------------------
-- 3. AREA PARKIR (area motor dan area mobil dipisah)
-- ---------------------------------------------------------------------
CREATE TABLE area_parkir (
  id              INT AUTO_INCREMENT PRIMARY KEY,
  nama_area       VARCHAR(100) NOT NULL,
  jenis_kendaraan ENUM('motor', 'mobil') NOT NULL,   -- area ini khusus motor atau khusus mobil
  keterangan      VARCHAR(255)
);

-- ---------------------------------------------------------------------
-- 4. SLOT PARKIR (berada di satu area)
-- ---------------------------------------------------------------------
CREATE TABLE slot_parkir (
  id        INT AUTO_INCREMENT PRIMARY KEY,
  area_id   INT NOT NULL,
  kode_slot VARCHAR(20) NOT NULL,
  status    ENUM('kosong', 'dipesan', 'terisi') NOT NULL DEFAULT 'kosong',
  UNIQUE KEY uq_slot_per_area (area_id, kode_slot),
  CONSTRAINT fk_slot_area
    FOREIGN KEY (area_id) REFERENCES area_parkir(id) ON DELETE CASCADE
);

-- ---------------------------------------------------------------------
-- 5. RESERVASI (menghubungkan user, kendaraan, dan slot)
-- ---------------------------------------------------------------------
CREATE TABLE reservasi (
  id           INT AUTO_INCREMENT PRIMARY KEY,
  user_id      INT NOT NULL,
  kendaraan_id INT NOT NULL,
  slot_id      INT NOT NULL,
  waktu_pesan  TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  waktu_masuk  DATETIME NULL,                        -- terisi saat check-in
  waktu_keluar DATETIME NULL,                        -- terisi saat check-out
  durasi_menit INT NULL,                             -- dihitung saat check-out
  status       ENUM('dipesan', 'aktif', 'selesai', 'dibatalkan') NOT NULL DEFAULT 'dipesan',
  CONSTRAINT fk_reservasi_user
    FOREIGN KEY (user_id) REFERENCES users(id),
  CONSTRAINT fk_reservasi_kendaraan
    FOREIGN KEY (kendaraan_id) REFERENCES kendaraan(id),
  CONSTRAINT fk_reservasi_slot
    FOREIGN KEY (slot_id) REFERENCES slot_parkir(id)
);

-- ---------------------------------------------------------------------
-- TABEL TEKNIS: REFRESH TOKEN (bukan entitas bisnis)
-- ---------------------------------------------------------------------
CREATE TABLE refresh_tokens (
  id          INT AUTO_INCREMENT PRIMARY KEY,
  user_id     INT NOT NULL,
  token       VARCHAR(255) NOT NULL UNIQUE,
  kedaluwarsa DATETIME NOT NULL,
  CONSTRAINT fk_refresh_user
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- ---------------------------------------------------------------------
-- DATA CONTOH (boleh diubah atau dihapus)
-- ---------------------------------------------------------------------
INSERT INTO area_parkir (nama_area, jenis_kendaraan, keterangan) VALUES
  ('Parkir Motor A', 'motor', 'Area contoh untuk motor'),
  ('Parkir Mobil A', 'mobil', 'Area contoh untuk mobil');

INSERT INTO slot_parkir (area_id, kode_slot) VALUES
  (1, 'M-01'), (1, 'M-02'), (1, 'M-03'),
  (2, 'C-01'), (2, 'C-02'), (2, 'C-03');

-- CATATAN ATURAN YANG TIDAK BISA DIJAGA OLEH DATABASE SENDIRI:
-- Reservasi hanya boleh dibuat jika kendaraan.jenis sama dengan
-- area_parkir.jenis_kendaraan dari slot yang dipilih (motor hanya di area motor,
-- mobil hanya di area mobil). Aturan ini dicek di API sebelum data disimpan.
