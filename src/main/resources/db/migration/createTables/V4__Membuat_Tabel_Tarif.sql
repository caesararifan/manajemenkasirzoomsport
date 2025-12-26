CREATE TABLE tarif(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nama_tarif VARCHAR(255) NOT NULL,
    harga_per_jam DECIMAL(10, 2) NOT NULL,
    harga_paket DECIMAL(10, 2) DEFAULT NULL,
    minimum_waktu INT DEFAULT 0,
    berlaku_dari TIME NOT NULL,
    berlaku_sampai TIME NOT NULL
);