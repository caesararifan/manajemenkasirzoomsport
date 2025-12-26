CREATE TABLE detail_transaksi (
    id_detail BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_transaksi BIGINT NOT NULL,
    id_produk BIGINT NOT NULL,
    jumlah INT NOT NULL,
    harga_saat_jual DECIMAL(10, 2) NOT NULL,
    subtotal DECIMAL(10, 2) NOT NULL,
    
    -- Membuat relasi/foreign key ke tabel transaksi dan produk
    CONSTRAINT fk_detail_to_transaksi 
        FOREIGN KEY (id_transaksi) REFERENCES transaksi(id_transaksi),
    
    CONSTRAINT fk_detail_to_produk 
        FOREIGN KEY (id_produk) REFERENCES produk(id)
);