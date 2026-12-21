
package com.example.myapplication.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.Coffee

class CoffeeViewModel : ViewModel() {

    private val _daftarCoffee = mutableStateListOf<Coffee>()

    val daftarCoffee: List<Coffee>
        get() = _daftarCoffee

    init {
        tambahDataAwal()
    }

    private fun tambahDataAwal() {
        _daftarCoffee.addAll(
            listOf(
                Coffee(
                    id = 1,
                    nama = "Kopi Susu Gula Aren",
                    kategoriId = 1,
                    harga = 18000.0,
                    deskripsi = "Espresso, susu segar, dan gula aren",
                    stok = 20
                ),
                Coffee(
                    id = 2,
                    nama = "Americano",
                    kategoriId = 1,
                    harga = 15000.0,
                    deskripsi = "Kopi espresso dengan air",
                    stok = 15
                ),
                Coffee(
                    id = 3,
                    nama = "Matcha Latte",
                    kategoriId = 2,
                    harga = 22000.0,
                    deskripsi = "Matcha dengan susu segar",
                    stok = 12
                ),
                Coffee(
                    id = 4,
                    nama = "Chocolate Latte",
                    kategoriId = 2,
                    harga = 20000.0,
                    deskripsi = "Cokelat dengan susu creamy",
                    stok = 10
                ),
                Coffee(
                    id = 5,
                    nama = "Croissant",
                    kategoriId = 3,
                    harga = 16000.0,
                    deskripsi = "Roti pastry renyah dan lembut",
                    stok = 8
                )
            )
        )
    }

    fun tambahCoffee(coffee: Coffee) {
        val idBaru = (_daftarCoffee.maxOfOrNull { it.id } ?: 0) + 1

        _daftarCoffee.add(
            coffee.copy(id = idBaru)
        )
    }

    fun ubahCoffee(coffee: Coffee) {
        val index = _daftarCoffee.indexOfFirst {
            it.id == coffee.id
        }

        if (index != -1) {
            _daftarCoffee[index] = coffee
        }
    }

    fun hapusCoffee(id: Int) {
        _daftarCoffee.removeAll {
            it.id == id
        }
    }
}
