-- V12__Tambahan_Index_Untuk_Laporan.sql
-- AMAN: Cek dulu sebelum buat index

-- Cek apakah index sudah ada
SET @index_exists = (
    SELECT COUNT(*) 
    FROM INFORMATION_SCHEMA.STATISTICS 
    WHERE TABLE_SCHEMA = 'manajemen_zoomsport' 
      AND TABLE_NAME = 'transaksi' 
      AND INDEX_NAME = 'idx_transaksi_waktu_selesai'
);

-- Buat index hanya jika belum ada
SET @sql = IF(@index_exists = 0,
    'CREATE INDEX idx_transaksi_waktu_selesai ON transaksi(waktu_selesai)',
    'SELECT ''Index idx_transaksi_waktu_selesai sudah ada, skip'' AS message'
);
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- Tambah index lain jika ada (contoh)
-- SET @index_exists2 = (SELECT COUNT(*) FROM INFORMATION_SCHEMA.STATISTICS WHERE ...);
-- SET @sql = IF(@index_exists2 = 0, 'CREATE INDEX idx_nama ON tabel(kolom)', 'SELECT ''skip''');
-- PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;