-- V13__add_shift_to_transaksi.sql
-- AMAN: Update dulu id_shift → baru NOT NULL

-- Cek kolom id_shift
SET @column_exists = (
    SELECT COUNT(*) 
    FROM INFORMATION_SCHEMA.COLUMNS 
    WHERE TABLE_SCHEMA = 'manajemen_zoomsport' 
      AND TABLE_NAME = 'transaksi' 
      AND COLUMN_NAME = 'id_shift'
);

-- Cek tabel shift
SET @table_shift_exists = (
    SELECT COUNT(*) 
    FROM INFORMATION_SCHEMA.TABLES 
    WHERE TABLE_SCHEMA = 'manajemen_zoomsport' 
      AND TABLE_NAME = 'shift'
);

-- Tambah kolom jika belum ada
SET @sql = IF(@column_exists = 0,
    'ALTER TABLE transaksi ADD COLUMN id_shift BIGINT',
    'SELECT ''Kolom id_shift sudah ada, skip tambah kolom'' AS message'
);
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- UPDATE id_shift dari shift AKTIF (HARUS DIJALANKAN!)
SET @sql = IF(@column_exists = 1 AND @table_shift_exists = 1,
    'UPDATE transaksi 
     SET id_shift = (SELECT id FROM shift WHERE status = ''AKTIF'' LIMIT 1) 
     WHERE id_shift IS NULL',
    'SELECT ''Skip update id_shift (tabel shift belum ada)'' AS message'
);
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- Jadikan NOT NULL hanya jika semua data sudah terisi
SET @has_null = (
    SELECT COUNT(*) 
    FROM transaksi 
    WHERE id_shift IS NULL
);

SET @sql = IF(@column_exists = 1 AND @has_null = 0,
    'ALTER TABLE transaksi MODIFY COLUMN id_shift BIGINT NOT NULL',
    'SELECT ''Skip NOT NULL: masih ada NULL atau kolom belum ada'' AS message'
);
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- Tambah constraint
SET @constraint_exists = (
    SELECT COUNT(*) 
    FROM INFORMATION_SCHEMA.TABLE_CONSTRAINTS 
    WHERE TABLE_SCHEMA = 'manajemen_zoomsport' 
      AND TABLE_NAME = 'transaksi' 
      AND CONSTRAINT_NAME = 'fk_transaksi_shift'
);

SET @sql = IF(@table_shift_exists = 1 AND @column_exists = 1 AND @constraint_exists = 0,
    'ALTER TABLE transaksi ADD CONSTRAINT fk_transaksi_shift FOREIGN KEY (id_shift) REFERENCES shift(id)',
    'SELECT ''Constraint sudah ada atau tabel shift belum ada'' AS message'
);
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;