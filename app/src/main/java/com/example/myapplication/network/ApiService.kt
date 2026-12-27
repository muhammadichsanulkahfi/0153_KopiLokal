package com.example.myapplication.network

import retrofit2.Response
import retrofit2.http.*

// ==================== AUTH ====================

data class RegisterRequest(
    val nama: String,
    val email: String,
    val password: String
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class AuthResponse(
    val message: String?,
    val user: UserResponse?,
    val accessToken: String?,
    val refreshToken: String?
)

data class UserResponse(
    val id: Int,
    val nama: String,
    val email: String,
    val role: String
)

// ==================== GENERAL ====================

data class MessageResponse(
    val message: String?,
    val id: Int? = null
)

// ==================== KATEGORI ====================

data class KategoriResponse(
    val id: Int,
    val nama_kategori: String,
    val deskripsi: String?
)

data class KategoriRequest(
    val nama_kategori: String,
    val deskripsi: String? = null
)

// ==================== COFFEE ====================

data class CoffeeResponse(
    val id: Int,
    val nama: String,
    val kategori_id: Int,
    val nama_kategori: String?,
    val harga: Double,
    val deskripsi: String?,
    val stok: Int,
    val gambar: String?
)

data class CoffeeRequest(
    val nama: String,
    val kategori_id: Int,
    val harga: Double,
    val deskripsi: String? = null,
    val stok: Int = 0,
    val gambar: String? = null
)

// ==================== PESANAN ====================

data class PesananItemRequest(
    val coffee_id: Int,
    val jumlah: Int
)

data class PesananRequest(
    val items: List<PesananItemRequest>
)

data class PesananCreateResponse(
    val message: String?,
    val pesanan_id: Int,
    val total_harga: Double
)

data class DetailPesananResponse(
    val id: Int,
    val pesanan_id: Int,
    val coffee_id: Int,
    val jumlah: Int,
    val harga_satuan: Double,
    val subtotal: Double,
    val nama: String?,
    val gambar: String?
)

data class PesananResponse(
    val id: Int,
    val user_id: Int,
    val total_harga: Double,
    val status: String,
    val items: List<DetailPesananResponse> = emptyList()
)

data class StatusPesananRequest(
    val status: String
)

// ==================== TRANSAKSI ====================

data class TransaksiRequest(
    val pesanan_id: Int,
    val metode_pembayaran: String
)

data class TransaksiCreateResponse(
    val message: String?,
    val id: Int,
    val status_pembayaran: String
)

data class TransaksiResponse(
    val id: Int,
    val pesanan_id: Int,
    val metode_pembayaran: String,
    val status_pembayaran: String
)

data class StatusTransaksiRequest(
    val status_pembayaran: String
)

// ==================== API SERVICE ====================

interface ApiService {

    // AUTH

    @POST("auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): Response<AuthResponse>

    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<AuthResponse>

    // KATEGORI

    @GET("kategori")
    suspend fun getKategori(): Response<List<KategoriResponse>>

    @POST("kategori")
    suspend fun createKategori(
        @Header("Authorization") token: String,
        @Body request: KategoriRequest
    ): Response<KategoriResponse>

    @PUT("kategori/{id}")
    suspend fun updateKategori(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body request: KategoriRequest
    ): Response<MessageResponse>

    @DELETE("kategori/{id}")
    suspend fun deleteKategori(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<MessageResponse>

    // COFFEE

    @GET("coffee")
    suspend fun getCoffee(): Response<List<CoffeeResponse>>

    @GET("coffee/{id}")
    suspend fun getCoffeeDetail(
        @Path("id") id: Int
    ): Response<CoffeeResponse>

    @POST("coffee")
    suspend fun createCoffee(
        @Header("Authorization") token: String,
        @Body request: CoffeeRequest
    ): Response<MessageResponse>

    @PUT("coffee/{id}")
    suspend fun updateCoffee(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body request: CoffeeRequest
    ): Response<MessageResponse>

    @DELETE("coffee/{id}")
    suspend fun deleteCoffee(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<MessageResponse>

    // PESANAN

    @POST("pesanan")
    suspend fun createPesanan(
        @Header("Authorization") token: String,
        @Body request: PesananRequest
    ): Response<PesananCreateResponse>

    @GET("pesanan/me")
    suspend fun getMyPesanan(
        @Header("Authorization") token: String
    ): Response<List<PesananResponse>>

    @PATCH("pesanan/{id}/status")
    suspend fun updateStatusPesanan(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body request: StatusPesananRequest
    ): Response<MessageResponse>

    // TRANSAKSI

    @POST("transaksi")
    suspend fun createTransaksi(
        @Header("Authorization") token: String,
        @Body request: TransaksiRequest
    ): Response<TransaksiCreateResponse>

    @GET("transaksi/me")
    suspend fun getMyTransaksi(
        @Header("Authorization") token: String
    ): Response<List<TransaksiResponse>>

    @PATCH("transaksi/{id}/status")
    suspend fun updateStatusTransaksi(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body request: StatusTransaksiRequest
    ): Response<MessageResponse>
}