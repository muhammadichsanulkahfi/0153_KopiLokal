package com.example.myapplication.model

data class Coffee(
    val id: Int = 0,
    val nama: String,
    val kategoriId: Int,
    val harga: Double,
    val deskripsi: String,
    val stok: Int,
    val gambar: String = ""
) {
    val tersedia: Boolean
        get() = stok > 0
}



enabled = coffee.tersedia,
if (coffee.tersedia) "+ Pesan" else "Stok Habis"