
package com.example.myapplication.view.uicontroller

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.Pesanan

private val HistoryBrown = Color(0xFF5D3825)
private val HistoryCream = Color(0xFFF7F0E5)

@Composable
fun RiwayatPesananScreen(
    daftarPesanan: List<Pesanan> = emptyList()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(HistoryCream)
            .padding(18.dp)
    ) {
        Text(
            text = "Riwayat Pesanan",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = HistoryBrown
        )

        Text(
            text = "Daftar transaksi KopiLokal kamu",
            color = Color.Gray,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (daftarPesanan.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("☕", fontSize = 60.sp)

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Belum ada riwayat pesanan",
                        fontWeight = FontWeight.Bold,
                        color = HistoryBrown
                    )

                    Text(
                        text = "Pesanan yang sudah checkout akan muncul di sini",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(daftarPesanan) { pesanan ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = "Pesanan #${pesanan.id}",
                                fontWeight = FontWeight.Bold,
                                color = HistoryBrown,
                                fontSize = 17.sp
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Tanggal: ${pesanan.tanggalPesanan}",
                                color = Color.Gray,
                                fontSize = 13.sp
                            )

                            Text(
                                text = "Total: Rp ${"%,.0f".format(pesanan.totalHarga)}",
                                fontWeight = FontWeight.Bold,
                                color = HistoryBrown
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = HistoryCream
                            ) {
                                Text(
                                    text = "Status: ${pesanan.status}",
                                    modifier = Modifier.padding(
                                        horizontal = 10.dp,
                                        vertical = 6.dp
                                    ),
                                    color = HistoryBrown,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
