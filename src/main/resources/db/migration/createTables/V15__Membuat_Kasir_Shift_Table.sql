CREATE TABLE kasir_shift (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    kasir_id BIGINT NOT NULL,
    shift_id BIGINT,
    saldo_awal DECIMAL(15,2) NOT NULL,
    saldo_akhir DECIMAL(15,2),
    selisih_kas DECIMAL(15,2),
    total_penjualan_tunai DECIMAL(15,2) DEFAULT 0,
    total_penjualan_qris DECIMAL(15,2) DEFAULT 0,
    waktu_buka DATETIME NOT NULL,
    waktu_tutup DATETIME,
    status VARCHAR(20) NOT NULL DEFAULT 'OPEN',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (kasir_id) REFERENCES users(id),
    FOREIGN KEY (shift_id) REFERENCES shift(id)
);