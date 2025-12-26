CREATE TABLE meja(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nomor_meja VARCHAR(255) NOT NULL UNIQUE,
    tipe_meja ENUM('Pool', 'Caroom', 'VIP') NOT NULL,
    status ENUM('Kosong', 'Sedang Main', 'Billing Siap') DEFAULT 'Kosong' NOT NULL
)