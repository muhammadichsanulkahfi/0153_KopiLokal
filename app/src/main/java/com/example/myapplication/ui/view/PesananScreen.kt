package com.example.myapplication.ui.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.Coffee

private val OrderBrown = Color(0xFF5D3825)
private val OrderCream = Color(0xFFF7F0E5)

@Composable
fun PesananScreen(
    cartItems: List<Coffee> = emptyList(),
    onAddItem: (Coffee) -> Unit = {},
    onRemoveItem: (Coffee) -> Unit = {},
    onCheckout: () -> Unit = {}
) {
    val totalHarga = cartItems.sumOf { it.harga }
    val groupedItems = cartItems.groupBy { it.id }

    var metodePembayaran by remember { mutableStateOf("QRIS") }
    var tampilPembayaran by remember { mutableStateOf(false) }
    var tampilBerhasil by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OrderCream)
            .padding(18.dp)
    ) {
        Text(
            "Pesanan Saya 🛒",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = OrderBrown
        )

        Text(
            "Nikmati kopi favoritmu!",
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (cartItems.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🛒", fontSize = 65.sp)

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        "Keranjang Masih Kosong",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = OrderBrown
                    )

                    Text(
                        "Yuk, pilih kopi favoritmu!",
                        color = Color.Gray
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        "Ringkasan Pesanan",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = OrderBrown
                    )
                }

                items(groupedItems.values.toList()) { daftarItem ->
                    val coffee = daftarItem.first()
                    val quantity = daftarItem.size

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(15.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("☕", fontSize = 38.sp)

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    coffee.nama,
                                    fontWeight = FontWeight.Bold,
                                    color = OrderBrown
                                )

                                Text(
                                    "Rp ${"%,.0f".format(coffee.harga)}",
                                    color = Color.Gray,
                                    fontSize = 13.sp
                                )

                                Text(
                                    "Subtotal: Rp ${"%,.0f".format(coffee.harga * quantity)}",
                                    color = OrderBrown,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = {
                                        onRemoveItem(coffee)
                                    }
                                ) {
                                    Text(
                                        "−",
                                        color = OrderBrown,
                                        fontSize = 22.sp
                                    )
                                }

                                Text(
                                    "$quantity",
                                    fontWeight = FontWeight.Bold
                                )

                                IconButton(
                                    onClick = {
                                        onAddItem(coffee)
                                    }
                                ) {
                                    Text(
                                        "+",
                                        color = OrderBrown,
                                        fontSize = 22.sp
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    Text(
                        "Metode Pembayaran",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = OrderBrown
                    )
                }

                item {
                    val metode = listOf(
                        Triple("QRIS", "▦", "Scan kode QR"),
                        Triple("Transfer Bank", "🏦", "Transfer melalui bank"),
                        Triple("COD", "🚚", "Bayar di tempat"),
                        Triple("GoPay", "", "Pembayaran melalui GoPay"),
                        Triple("OVO", "", "Pembayaran melalui OVO"),
                        Triple("DANA", "", "Pembayaran melalui DANA"),
                        Triple("ShopeePay", "", "Pembayaran melalui ShopeePay"),
                        Triple(
                            "Kartu Debit/Kredit",
                            "💳",
                            "Visa, Mastercard, dan kartu lainnya"
                        ),
                        Triple(
                            "Tunai di Kasir",
                            "💵",
                            "Bayar langsung di kasir KopiLokal"
                        )
                    )

                    Column(
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        metode.forEach { (nama, simbol, deskripsi) ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        metodePembayaran = nama
                                    },
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor =
                                        if (metodePembayaran == nama)
                                            Color(0xFFEAD9C8)
                                        else
                                            Color.White
                                ),
                                border =
                                    if (metodePembayaran == nama)
                                        BorderStroke(
                                            1.5.dp,
                                            OrderBrown
                                        )
                                    else null
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(15.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    if (
                                        nama in listOf(
                                            "DANA",
                                            "OVO",
                                            "GoPay",
                                            "ShopeePay"
                                        )
                                    ) {
                                        LogoPembayaran(nama)
                                    } else {
                                        Text(
                                            simbol,
                                            fontSize = 28.sp
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(14.dp))

                                    Column(
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text(
                                            nama,
                                            fontWeight = FontWeight.Bold,
                                            color = OrderBrown
                                        )

                                        Text(
                                            deskripsi,
                                            fontSize = 12.sp,
                                            color = Color.Gray
                                        )
                                    }

                                    RadioButton(
                                        selected = metodePembayaran == nama,
                                        onClick = {
                                            metodePembayaran = nama
                                        },
                                        colors = RadioButtonDefaults.colors(
                                            selectedColor = OrderBrown
                                        )
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {
                            Text(
                                "Rincian Pembayaran",
                                fontWeight = FontWeight.Bold,
                                color = OrderBrown,
                                fontSize = 17.sp
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Total Item", color = Color.Gray)
                                Text("${cartItems.size} produk")
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            HorizontalDivider(color = OrderCream)

                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    "Total Pembayaran",
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    "Rp ${"%,.0f".format(totalHarga)}",
                                    fontSize = 19.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = OrderBrown
                                )
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Button(
                                onClick = {
                                    tampilPembayaran = true
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(53.dp),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = OrderBrown
                                )
                            ) {
                                Text(
                                    "CHECKOUT SEKARANG",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp
                                )
                            }

                            Spacer(modifier = Modifier.height(5.dp))

                            Text(
                                "Terima kasih telah memilih KopiLokal ❤️",
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Center,
                                color = Color.Gray,
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }
        }
    }

    // Dialog detail pembayaran
    if (tampilPembayaran) {
        AlertDialog(
            onDismissRequest = {
                tampilPembayaran = false
            },
            title = {
                Text(
                    "Detail Pembayaran",
                    color = OrderBrown,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "Metode: $metodePembayaran",
                        fontWeight = FontWeight.Bold,
                        color = OrderBrown
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        "Total Pembayaran",
                        color = Color.Gray
                    )

                    Text(
                        "Rp ${"%,.0f".format(totalHarga)}",
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        color = OrderBrown
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    when (metodePembayaran) {
                        "QRIS" -> {
                            TampilanQRIS(totalHarga)
                        }

                        "Transfer Bank" -> {
                            Text("🏦", fontSize = 45.sp)

                            Text(
                                "Bank BRI",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = OrderBrown
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text("Nomor Rekening Contoh")

                            Text(
                                "0000 1234 5678",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            )

                            Text("Atas Nama: KopiLokal")

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                "Rekening hanya contoh untuk simulasi.",
                                color = Color.Gray,
                                fontSize = 11.sp,
                                textAlign = TextAlign.Center
                            )
                        }

                        "COD" -> {
                            Text("🚚", fontSize = 50.sp)

                            Text(
                                "Bayar di Tempat",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = OrderBrown
                            )

                            Text(
                                "Pembayaran dilakukan ketika pesanan diterima.",
                                color = Color.Gray,
                                fontSize = 12.sp,
                                textAlign = TextAlign.Center
                            )
                        }

                        "GoPay", "OVO", "DANA", "ShopeePay" -> {
                            LogoPembayaran(metodePembayaran)

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                "Pembayaran $metodePembayaran",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = OrderBrown
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                "Kamu akan diarahkan ke aplikasi $metodePembayaran untuk menyelesaikan pembayaran.",
                                color = Color.Gray,
                                fontSize = 12.sp,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                "SIMULASI PEMBAYARAN",
                                color = OrderBrown,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        }

                        "Kartu Debit/Kredit" -> {
                            Text("💳", fontSize = 48.sp)

                            Text(
                                "Kartu Debit/Kredit",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = OrderBrown
                            )

                            Text(
                                "Pembayaran menggunakan kartu Visa, Mastercard, atau kartu lainnya.",
                                color = Color.Gray,
                                fontSize = 12.sp,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                "SIMULASI — data kartu tidak diminta",
                                color = OrderBrown,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                textAlign = TextAlign.Center
                            )
                        }

                        "Tunai di Kasir" -> {
                            Text("💵", fontSize = 48.sp)

                            Text(
                                "Bayar Tunai di Kasir",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = OrderBrown
                            )

                            Text(
                                "Tunjukkan ringkasan pesanan kepada kasir dan bayar langsung di kasir KopiLokal.",
                                color = Color.Gray,
                                fontSize = 12.sp,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (cartItems.isNotEmpty()) {
                            onCheckout()
                            tampilPembayaran = false
                            tampilBerhasil = true
                        }
                    }
                ) {
                    Text(
                        if (
                            metodePembayaran == "COD" ||
                            metodePembayaran == "Tunai di Kasir"
                        )
                            "Buat Pesanan"
                        else
                            "Konfirmasi",
                        color = OrderBrown
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        tampilPembayaran = false
                    }
                ) {
                    Text("Kembali", color = OrderBrown)
                }
            }
        )
    }

    // Dialog berhasil
    if (tampilBerhasil) {
        AlertDialog(
            onDismissRequest = {
                tampilBerhasil = false
            },
            title = {
                Text("Pesanan Berhasil! 🎉")
            },
            text = {
                Text(
                    "Metode pembayaran: $metodePembayaran\n\n" +
                            when (metodePembayaran) {
                                "COD" ->
                                    "Silakan bayar ketika pesanan diterima."

                                "Tunai di Kasir" ->
                                    "Silakan lakukan pembayaran langsung di kasir KopiLokal."

                                else ->
                                    "Pesanan berhasil dibuat dalam simulasi KopiLokal."
                            } +
                            "\n\nTerima kasih sudah memesan di KopiLokal."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        tampilBerhasil = false
                    }
                ) {
                    Text("Selesai", color = OrderBrown)
                }
            }
        )
    }
}

// Logo pembayaran bergaya brand
@Composable
fun LogoPembayaran(nama: String) {
    val warna = when (nama) {
        "DANA" -> Color(0xFF118EEA)
        "OVO" -> Color(0xFF4C2A86)
        "GoPay" -> Color(0xFF087BFA)
        "ShopeePay" -> Color(0xFFEE4D2D)
        else -> OrderBrown
    }

    Surface(
        modifier = Modifier.size(
            width = 100.dp,
            height = 42.dp
        ),
        color = warna,
        shape = RoundedCornerShape(10.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = nama,
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}

// Tampilan QRIS simulasi
@Composable
fun TampilanQRIS(totalHarga: Double) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color(0xFFF7F0E5),
                RoundedCornerShape(18.dp)
            )
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "☕ KopiLokal",
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            color = OrderBrown
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            "Scan QR Code Pembayaran",
            color = Color.Gray,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Canvas(
            modifier = Modifier
                .size(190.dp)
                .background(Color.White)
                .padding(8.dp)
        ) {
            val jumlah = 21
            val kotak = size.width / jumlah

            for (y in 0 until jumlah) {
                for (x in 0 until jumlah) {
                    val areaPola =
                        (x < 7 && y < 7) ||
                                (x >= 14 && y < 7) ||
                                (x < 7 && y >= 14)

                    val hitam =
                        (x * 13 + y * 7 + x * y * 3) % 11 < 5 ||
                                (x + y * 2) % 7 == 0

                    if (!areaPola && hitam) {
                        drawRect(
                            color = Color(0xFF241A15),
                            topLeft = Offset(
                                x * kotak,
                                y * kotak
                            ),
                            size = Size(kotak, kotak)
                        )
                    }
                }
            }

            val posisi = listOf(
                Pair(0, 0),
                Pair(14, 0),
                Pair(0, 14)
            )

            posisi.forEach { (x, y) ->
                val px = x * kotak
                val py = y * kotak

                drawRect(
                    Color(0xFF241A15),
                    Offset(px, py),
                    Size(kotak * 7, kotak * 7)
                )

                drawRect(
                    Color.White,
                    Offset(px + kotak, py + kotak),
                    Size(kotak * 5, kotak * 5)
                )

                drawRect(
                    Color(0xFF241A15),
                    Offset(px + kotak * 2, py + kotak * 2),
                    Size(kotak * 3, kotak * 3)
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Surface(
            color = Color(0xFFEAD9C8),
            shape = RoundedCornerShape(20.dp)
        ) {
            Text(
                "QRIS SIMULASI",
                modifier = Modifier.padding(
                    horizontal = 14.dp,
                    vertical = 6.dp
                ),
                color = OrderBrown,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            "TOTAL PEMBAYARAN",
            fontSize = 11.sp,
            color = Color.Gray
        )

        Text(
            "Rp ${"%,.0f".format(totalHarga)}",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = OrderBrown
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            "QR hanya untuk tampilan demonstrasi dan tidak dapat dipindai untuk pembayaran.",
            fontSize = 10.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )
    }
}