
package com.example.myapplication.model

data class Transaksi(
    val id: Int = 0,
    val pesananId: Int,
    val metodePembayaran: String,
    val tanggalTransaksi: String,
    val statusPembayaran: String = "Belum Dibayar"
)
