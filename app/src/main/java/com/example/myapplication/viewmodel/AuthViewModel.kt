
package com.example.myapplication.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.User

class AuthViewModel : ViewModel() {

    private val daftarUser = mutableStateListOf<User>()

    var userAktif = mutableStateOf<User?>(null)
        private set

    var pesanError = mutableStateOf("")
        private set

    fun register(
        nama: String,
        email: String,
        password: String
    ): Boolean {

        if (nama.isBlank() || email.isBlank() || password.isBlank()) {
            pesanError.value = "Semua kolom harus diisi"
            return false
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            pesanError.value = "Format email tidak valid"
            return false
        }

        if (password.length < 6) {
            pesanError.value = "Password minimal 6 karakter"
            return false
        }

        if (daftarUser.any { it.email.equals(email, ignoreCase = true) }) {
            pesanError.value = "Email sudah terdaftar"
            return false
        }

        val userBaru = User(
            id = (daftarUser.maxOfOrNull { it.id } ?: 0) + 1,
            nama = nama,
            email = email,
            password = password,
            role = "PELANGGAN"
        )

        daftarUser.add(userBaru)
        userAktif.value = userBaru
        pesanError.value = ""

        return true
    }

    fun login(
        email: String,
        password: String
    ): Boolean {

        val user = daftarUser.find {
            it.email.equals(email, ignoreCase = true) &&
                    it.password == password
        }

        if (user != null) {
            userAktif.value = user
            pesanError.value = ""
            return true
        }

        pesanError.value = "Email atau password salah"
        return false
    }

    fun logout() {
        userAktif.value = null
        pesanError.value = ""
    }
}
