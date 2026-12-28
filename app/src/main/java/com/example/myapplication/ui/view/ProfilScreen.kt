
package com.example.myapplication.ui.view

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
import androidx.compose.ui.text.style.TextOverflow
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
    val namaTampilan = nama.trim().ifEmpty {
        "Pengguna KopiLokal"
    }

    val emailTampilan = email.trim().ifEmpty {
        "Email belum tersedia"
    }

    val roleTampilan = role.trim()
        .ifEmpty { "PELANGGAN" }
        .uppercase()

    val inisial = namaTampilan.firstOrNull()
        ?.uppercase() ?: "K"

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
                text = inisial,
                fontSize = 45.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = namaTampilan,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = ProfileBrown,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(8.dp))

        Surface(
            color = Color(0xFFEAD9C8),
            shape = RoundedCornerShape(20.dp)
        ) {
            Text(
                text = roleTampilan,
                modifier = Modifier.padding(
                    horizontal = 16.dp,
                    vertical = 6.dp
                ),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = ProfileBrown
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 2.dp
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Text(
                    text = "Informasi Akun",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = ProfileBrown
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = "Nama Lengkap",
                    color = ProfileLight,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = namaTampilan,
                    fontWeight = FontWeight.Medium,
                    color = ProfileBrown,
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(15.dp))

                HorizontalDivider(
                    color = ProfileCream
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "Email",
                    color = ProfileLight,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = emailTampilan,
                    fontWeight = FontWeight.Medium,
                    color = ProfileBrown,
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(15.dp))

                HorizontalDivider(
                    color = ProfileCream
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "Hak Akses",
                    color = ProfileLight,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = roleTampilan,
                    fontWeight = FontWeight.Medium,
                    color = ProfileBrown,
                    fontSize = 15.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = onEditProfile,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = ProfileBrown
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Edit Profil",
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = onLogout,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = ProfileBrown
            )
        ) {
            Text(
                text = "Keluar",
                fontWeight = FontWeight.Bold
            )
        }
    }
}
