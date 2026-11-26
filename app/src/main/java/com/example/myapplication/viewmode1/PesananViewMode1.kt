
package com.example.myapplication.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.Coffee
import com.example.myapplication.model.Pesanan
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PesananViewModel : ViewModel() {

    private val _keranjang = mutableStateListOf<Coffee>()
    val keranjang: List<Coffee>
        get() = _keranjang

    private val _riwayatPesanan = mutableStateListOf<Pesanan>()
    val riwayatPesanan: List<Pesanan>
        get() = _riwayatPesanan

    val totalHarga: Double
        get() = _keranjang.sumOf { it.harga }

    val jumlahItem: Int
        get() = _keranjang.size

    fun tambahPesanan(coffee: Coffee) {
        if (coffee.stok > 0) {
            _keranjang.add(coffee)
        }
    }

    fun hapusPesanan(coffee: Coffee) {
        val index = _keranjang.indexOfLast {
            it.id == coffee.id
        }

        if (index != -1) {
            _keranjang.removeAt(index)
        }
    }

    fun kosongkanKeranjang() {
        _keranjang.clear()
    }

    fun checkout(): Boolean {
        if (_keranjang.isEmpty()) {
            return false
        }

        val tanggal = SimpleDateFormat(
            "dd-MM-yyyy HH:mm",
            Locale.getDefault()
        ).format(Date())

        val pesananBaru = Pesanan(
            id = (_riwayatPesanan.maxOfOrNull { it.id } ?: 0) + 1,
            userId = 1,
            tanggalPesanan = tanggal,
            totalHarga = totalHarga,
            status = "Menunggu"
        )

        _riwayatPesanan.add(pesananBaru)
        _keranjang.clear()

        return true
    }
}
