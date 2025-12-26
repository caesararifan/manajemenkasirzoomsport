-- 1. Menambahkan kolom 'status' (WAJIB untuk logika bisnis)
ALTER TABLE transaksi
ADD COLUMN status VARCHAR(50) NOT NULL DEFAULT 'BERJALAN';

-- 2. Menambahkan kolom 'id_tarif' (WAJIB untuk perhitungan)
-- Kita buat nullable dulu agar tidak error, lalu update datanya, baru set NOT NULL
ALTER TABLE transaksi
ADD COLUMN id_tarif BIGINT;

-- [Opsional tapi disarankan] Jika sudah ada data, isi data default
-- UPDATE transaksi SET id_tarif = 1 WHERE id_tarif IS NULL;
-- ALTER TABLE transaksi MODIFY COLUMN id_tarif BIGINT NOT NULL;

-- 3. Menambahkan Foreign Key untuk id_tarif
ALTER TABLE transaksi
ADD CONSTRAINT fk_tarif FOREIGN KEY (id_tarif) REFERENCES tarif(id);

-- 4. Memperbaiki kolom 'metode_pembayaran'
-- Mengubah ENUM agar sesuai (menambah 'DEBIT') dan membuatnya NULLABLE
ALTER TABLE transaksi
MODIFY COLUMN metode_pembayaran ENUM('TUNAI', 'DEBIT', 'QRIS') NULL;