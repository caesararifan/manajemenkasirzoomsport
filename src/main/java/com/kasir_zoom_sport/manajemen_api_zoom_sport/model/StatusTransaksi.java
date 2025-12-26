package com.kasir_zoom_sport.manajemen_api_zoom_sport.model;

public enum StatusTransaksi {
    BERJALAN,   // Meja sedang main, bill masih terbuka
    BILLING_SIAP, // Timer sudah stop, siap untuk bayar
    LUNAS,      // Transaksi sudah dibayar penuh
    BATAL       // Transaksi dibatalkan (void)
}