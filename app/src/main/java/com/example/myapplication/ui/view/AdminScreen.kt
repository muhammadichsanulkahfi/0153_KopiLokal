
package com.example.myapplication.view.uicontroller

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val AdminBrown = Color(0xFF5D3825)
private val AdminCream = Color(0xFFF7F0E5)
private val AdminLight = Color(0xFF9B6B4A)

@Composable
fun AdminScreen(
    totalMenu: Int = 0,
    totalPesanan: Int = 0,
    totalPelanggan: Int = 0,
    onManageMenu: () -> Unit = {},
    onManagePesanan: () -> Unit = {},
    onManagePelanggan: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AdminCream)
            .padding(20.dp)
    ) {
        Text(
            text = "Dashboard Admin",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = AdminBrown
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Selamat datang di pengelolaan KopiLokal",
            color = AdminLight
        )

        Spacer(modifier = Modifier.height(25.dp))

        AdminStatCard("Total Menu Kopi", totalMenu.toString())
        Spacer(modifier = Modifier.height(12.dp))

        AdminStatCard("Total Pesanan", totalPesanan.toString())
        Spacer(modifier = Modifier.height(12.dp))

        AdminStatCard("Total Pelanggan", totalPelanggan.toString())

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Kelola Kedai",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = AdminBrown
        )

        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = onManageMenu,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = AdminBrown
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Kelola Menu")
        }

        Button(
            onClick = onManagePesanan,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = AdminLight
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Kelola Pesanan")
        }

        OutlinedButton(
            onClick = onManagePelanggan,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Kelola Pelanggan",
                color = AdminBrown
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Keluar",
                color = AdminBrown
            )
        }
    }
}

@Composable
private fun AdminStatCard(
    judul: String,
    jumlah: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = judul,
                color = AdminLight,
                fontSize = 14.sp
            )

            Text(
                text = jumlah,
                color = AdminBrown,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
