CREATE TABLE transaksi(
    id_transaksi BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_meja BIGINT NOT NULL,
    id_kasir BIGINT NOT NULL,
    waktu_mulai DATETIME NOT NULL,
    waktu_selesai DATETIME,
    durasi_menit INT,
    total_sewa DECIMAL(10,2) DEFAULT 0.00,
    total_fnb DECIMAL (10,2) DEFAULT 0.00,
    diskon DECIMAL (10, 2) DEFAULT 0.00,
    pajak DECIMAL (10,2) DEFAULT 0.00,
    total_akhir DECIMAL (10,2) DEFAULT 0.00,
    metode_pembayaran ENUM('Tunai', 'Debit', 'QRIS') NOT NULL,

    CONSTRAINT fk_meja FOREIGN KEY (id_meja) REFERENCES meja(id),
    CONSTRAINT fk_kasir FOREIGN KEY (id_kasir) REFERENCES users(id)
);