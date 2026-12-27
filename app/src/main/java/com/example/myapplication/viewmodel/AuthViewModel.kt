
package com.example.myapplication.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.User
import com.example.myapplication.network.LoginRequest
import com.example.myapplication.network.RegisterRequest
import com.example.myapplication.network.RetrofitClient
import com.example.myapplication.network.TokenManager
import com.google.gson.JsonParser
import kotlinx.coroutines.launch

class AuthViewModel(
    private val tokenManager: TokenManager
) : ViewModel() {

    var userAktif = mutableStateOf<User?>(null)
        private set

    var pesanError = mutableStateOf("")
        private set

    var isLoading = mutableStateOf(false)
        private set

    fun register(
        nama: String,
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {
        if (nama.isBlank() || email.isBlank() || password.isBlank()) {
            pesanError.value = "Semua kolom harus diisi."
            return
        }

        if (password.length < 8) {
            pesanError.value = "Password minimal 8 karakter."
            return
        }

        viewModelScope.launch {
            isLoading.value = true
            pesanError.value = ""

            try {
                val response = RetrofitClient.apiService.register(
                    RegisterRequest(nama, email, password)
                )

                if (response.isSuccessful) {
                    val data = response.body()

                    if (
                        data?.user != null &&
                        data.accessToken != null &&
                        data.refreshToken != null
                    ) {
                        tokenManager.saveTokens(
                            data.accessToken,
                            data.refreshToken
                        )

                        userAktif.value = User(
                            id = data.user.id,
                            nama = data.user.nama,
                            email = data.user.email,
                            role = data.user.role.uppercase()
                        )

                        onSuccess()
                    } else {
                        pesanError.value = "Data registrasi tidak lengkap."
                    }
                } else {
                    pesanError.value = ambilPesanError(
                        response.errorBody()?.string(),
                        "Registrasi gagal."
                    )
                }
            } catch (e: Exception) {
                pesanError.value =
                    "Tidak dapat terhubung ke server. Periksa koneksi Wi-Fi."
            } finally {
                isLoading.value = false
            }
        }
    }

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {
        if (email.isBlank() || password.isBlank()) {
            pesanError.value = "Email dan password wajib diisi."
            return
        }

        viewModelScope.launch {
            isLoading.value = true
            pesanError.value = ""

            try {
                val response = RetrofitClient.apiService.login(
                    LoginRequest(email, password)
                )

                if (response.isSuccessful) {
                    val data = response.body()

                    if (
                        data?.user != null &&
                        data.accessToken != null &&
                        data.refreshToken != null
                    ) {
                        tokenManager.saveTokens(
                            data.accessToken,
                            data.refreshToken
                        )

                        userAktif.value = User(
                            id = data.user.id,
                            nama = data.user.nama,
                            email = data.user.email,
                            role = data.user.role.uppercase()
                        )

                        onSuccess()
                    } else {
                        pesanError.value = "Data login tidak lengkap."
                    }
                } else {
                    pesanError.value = ambilPesanError(
                        response.errorBody()?.string(),
                        "Login gagal."
                    )
                }
            } catch (e: Exception) {
                pesanError.value =
                    "Tidak dapat terhubung ke server. Periksa koneksi Wi-Fi."
            } finally {
                isLoading.value = false
            }
        }
    }

    fun logout() {
        tokenManager.clearTokens()
        userAktif.value = null
        pesanError.value = ""
    }

    private fun ambilPesanError(
        errorBody: String?,
        pesanDefault: String
    ): String {
        return try {
            JsonParser.parseString(errorBody)
                .asJsonObject
                .get("message")
                .asString
        } catch (e: Exception) {
            pesanDefault
        }
    }
}
