
package com.example.myapplication.view.uicontroller

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ProfileBrown = Color(0xFF5D3825)
private val ProfileCream = Color(0xFFF7F0E5)
private val ProfileLight = Color(0xFF9B6B4A)

@Composable
fun ProfilScreen(
    nama: String = "Pengguna KopiLokal",
    email: String = "pengguna@email.com",
    role: String = "PELANGGAN",
    onEditProfile: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ProfileCream)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Profil Saya",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = ProfileBrown
        )

        Spacer(modifier = Modifier.height(35.dp))

        Box(
            modifier = Modifier
                .size(110.dp)
                .background(ProfileBrown, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = nama.firstOrNull()?.uppercase() ?: "K",
                fontSize = 45.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = nama,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = ProfileBrown
        )

        Text(
            text = role,
            fontSize = 13.sp,
            color = ProfileLight
        )

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "Informasi Akun",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = ProfileBrown
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text("Nama Lengkap", color = ProfileLight)
                Text(
                    text = nama,
                    fontWeight = FontWeight.Medium,
                    color = ProfileBrown
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text("Email", color = ProfileLight)
                Text(
                    text = email,
                    fontWeight = FontWeight.Medium,
                    color = ProfileBrown
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = onEditProfile,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = ProfileBrown
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Edit Profil")
        }

        OutlinedButton(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Keluar",
                color = ProfileBrown
            )
        }
    }
}
