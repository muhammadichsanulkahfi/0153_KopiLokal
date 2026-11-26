
package com.example.myapplication.model

data class Pesanan(
    val id: Int = 0,
    val userId: Int,
    val tanggalPesanan: String,
    val totalHarga: Double,
    val status: String = "Menunggu"
)
