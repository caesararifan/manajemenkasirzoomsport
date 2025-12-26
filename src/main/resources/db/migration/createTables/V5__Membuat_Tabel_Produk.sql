CREATE TABLE produk(
    id_produk BIGINT AUTO_INCREMENT PRIMARY KEY,
    nama_produk VARCHAR(255) NOT NULL,
    harga DECIMAL(10, 2) NOT NULL,
    kategori ENUM('Minuman Dingin', 'Makanan Ringan', 'Rokok') NOT NULL,
    stok INT DEFAULT 0,
    batas_stok_minimum INT DEFAULT 0
);