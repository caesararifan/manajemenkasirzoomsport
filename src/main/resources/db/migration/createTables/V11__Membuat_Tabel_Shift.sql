-- V11__Membuat_Tabel_Shift.sql
-- UNTUK MYSQL

CREATE TABLE shift (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_kasir BIGINT NOT NULL,
    waktu_buka TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    waktu_tutup TIMESTAMP NULL,
    saldo_awal DECIMAL(12,2) NOT NULL,
    total_penjualan_tunai DECIMAL(12,2) DEFAULT 0,
    total_penjualan_qris DECIMAL(12,2) DEFAULT 0,
    selisih_kas DECIMAL(12,2) DEFAULT 0,
    status VARCHAR(20) NOT NULL DEFAULT 'AKTIF'
        CHECK (status IN ('AKTIF', 'SELESAI')),

    -- FOREIGN KEY: tabel `users`, kolom `id`
    CONSTRAINT fk_shift_kasir 
        FOREIGN KEY (id_kasir) REFERENCES users(id)
        ON DELETE RESTRICT
) ENGINE=InnoDB;

-- Index
CREATE INDEX idx_shift_kasir_status ON shift(id_kasir, status);
CREATE INDEX idx_shift_waktu_buka ON shift(waktu_buka);