
package com.example.myapplication.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.Coffee
import com.example.myapplication.network.CoffeeRequest
import com.example.myapplication.network.RetrofitClient
import com.example.myapplication.network.TokenManager
import kotlinx.coroutines.launch

class CoffeeViewModel(application: Application) :
    AndroidViewModel(application) {

    private val api = RetrofitClient.apiService
    private val tokenManager = TokenManager(application)

    private val _daftarCoffee = mutableStateListOf<Coffee>()

    val daftarCoffee: List<Coffee>
        get() = _daftarCoffee

    var loading by mutableStateOf(false)
        private set

    var pesanError by mutableStateOf<String?>(null)
        private set

    private fun getToken(): String? {
        val token = tokenManager.getAccessToken()

        if (token.isNullOrBlank()) {
            pesanError = "Silakan login terlebih dahulu"
            return null
        }

        return "Bearer $token"
    }

    init {
        ambilCoffee()
    }

    // Mengambil daftar menu dari API
    fun ambilCoffee() {
        if (loading) return

        viewModelScope.launch {
            loading = true
            pesanError = null

            try {
                val response = api.getCoffee()

                if (response.isSuccessful) {
                    val data = response.body().orEmpty()

                    _daftarCoffee.clear()
                    _daftarCoffee.addAll(
                        data.map {
                            Coffee(
                                id = it.id,
                                nama = it.nama,
                                kategoriId = it.kategori_id,
                                harga = it.harga,
                                deskripsi = it.deskripsi.orEmpty(),
                                stok = it.stok,
                                gambar = it.gambar.orEmpty()
                            )
                        }
                    )
                } else {
                    pesanError =
                        "Gagal mengambil menu: ${response.code()}"
                }
            } catch (e: Exception) {
                pesanError = "Koneksi gagal: ${e.message}"
            } finally {
                loading = false
            }
        }
    }

    // Memuat ulang daftar menu
    fun muatUlangMenu() {
        if (!loading) {
            ambilCoffee()
        }
    }

    fun tambahCoffee(coffee: Coffee) {
        val token = getToken() ?: return
        if (loading) return

        viewModelScope.launch {
            loading = true
            pesanError = null

            try {
                val request = CoffeeRequest(
                    nama = coffee.nama,
                    kategori_id = coffee.kategoriId,
                    harga = coffee.harga,
                    deskripsi = coffee.deskripsi,
                    stok = coffee.stok,
                    gambar = coffee.gambar
                )

                val response = api.createCoffee(token, request)

                if (response.isSuccessful) {
                    ambilCoffee()
                } else {
                    pesanError =
                        "Gagal menambahkan menu: ${response.code()}"
                }
            } catch (e: Exception) {
                pesanError = "Koneksi gagal: ${e.message}"
            } finally {
                loading = false
            }
        }
    }

    fun ubahCoffee(coffee: Coffee) {
        val token = getToken() ?: return
        if (loading) return

        viewModelScope.launch {
            loading = true
            pesanError = null

            try {
                val request = CoffeeRequest(
                    nama = coffee.nama,
                    kategori_id = coffee.kategoriId,
                    harga = coffee.harga,
                    deskripsi = coffee.deskripsi,
                    stok = coffee.stok,
                    gambar = coffee.gambar
                )

                val response = api.updateCoffee(
                    token,
                    coffee.id,
                    request
                )

                if (response.isSuccessful) {
                    ambilCoffee()
                } else {
                    pesanError =
                        "Gagal mengubah menu: ${response.code()}"
                }
            } catch (e: Exception) {
                pesanError = "Koneksi gagal: ${e.message}"
            } finally {
                loading = false
            }
        }
    }

    fun hapusCoffee(id: Int) {
        val token = getToken() ?: return
        if (loading) return

        viewModelScope.launch {
            loading = true
            pesanError = null

            try {
                val response = api.deleteCoffee(token, id)

                if (response.isSuccessful) {
                    ambilCoffee()
                } else {
                    pesanError =
                        "Gagal menghapus menu: ${response.code()}"
                }
            } catch (e: Exception) {
                pesanError = "Koneksi gagal: ${e.message}"
            } finally {
                loading = false
            }
        }
    }
}
