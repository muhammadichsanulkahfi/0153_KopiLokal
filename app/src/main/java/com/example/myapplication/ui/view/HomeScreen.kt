package com.example.myapplication.view.uicontroller

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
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
import com.example.myapplication.model.Coffee

private val Brown = Color(0xFF5D3825)
private val Cream = Color(0xFFF7F0E5)
private val LightBrown = Color(0xFF9B6B4A)

@Composable
fun HomeScreen(
    menu: List<Coffee> = emptyList(),
    onSeeMenu: () -> Unit = {},
    onAddCart: (Coffee) -> Unit = {},
    onProfile: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .padding(18.dp)
    ) {

        // HEADER
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "KopiLokal ☕",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = Brown
                )

                Text(
                    text = "Selamat datang di kedai kami!",
                    fontSize = 12.sp,
                    color = LightBrown
                )
            }

            Surface(
                onClick = onProfile,
                shape = RoundedCornerShape(50.dp),
                color = Color.White
            ) {
                Text(
                    text = "👤",
                    modifier = Modifier.padding(12.dp),
                    fontSize = 23.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        // BANNER PROMO
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Brown
            )
        ) {
            Column(
                modifier = Modifier.padding(22.dp)
            ) {
                Text(
                    text = "SPECIAL COFFEE",
                    color = Color(0xFFFFD9AD),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Nikmati Kopi\nFavoritmu",
                    color = Color.White,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 34.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Rasa lokal, kualitas istimewa.",
                    color = Cream,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(15.dp))

                Button(
                    onClick = onSeeMenu,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Cream,
                        contentColor = Brown
                    ),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        "Pesan Sekarang",
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "☕   🫘   🥐",
                    fontSize = 35.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        // KATEGORI
        Text(
            text = "Kategori Menu",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            color = Brown
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            CategoryItem("☕", "Coffee")
            CategoryItem("🍵", "Non Coffee")
            CategoryItem("🥐", "Snack")
        }

        Spacer(modifier = Modifier.height(22.dp))

        // MENU FAVORIT
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Menu Favorit",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = Brown
            )

            TextButton(onClick = onSeeMenu) {
                Text(
                    "Lihat Semua",
                    color = LightBrown
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(menu.take(5)) { coffee ->
                FavoriteCoffeeCard(
                    coffee = coffee,
                    onAddCart = {
                        onAddCart(coffee)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(15.dp))

        Text(
            text = "KopiLokal - Teman Setiap Cerita ☕",
            modifier = Modifier.fillMaxWidth(),
            color = LightBrown,
            fontSize = 11.sp
        )
    }
}

// KATEGORI MENU
@Composable
fun CategoryItem(
    emoji: String,
    title: String
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color.White
    ) {
        Column(
            modifier = Modifier.padding(
                horizontal = 15.dp,
                vertical = 12.dp
            ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                emoji,
                fontSize = 25.sp
            )

            Text(
                title,
                fontSize = 11.sp,
                color = Brown
            )
        }
    }
}

// GAMBAR SESUAI NAMA PRODUK
fun gambarCoffee(nama: String): String {
    return when {
        nama.contains("gula aren", ignoreCase = true) -> "☕"
        nama.contains("americano", ignoreCase = true) -> "🥤"
        nama.contains("matcha", ignoreCase = true) -> "🍵"
        nama.contains("chocolate", ignoreCase = true) -> "🍫"
        nama.contains("croissant", ignoreCase = true) -> "🥐"
        else -> "☕"
    }
}

// KARTU MENU FAVORIT
@Composable
fun FavoriteCoffeeCard(
    coffee: Coffee,
    onAddCart: () -> Unit
) {
    Card(
        modifier = Modifier.width(165.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            // GAMBAR PRODUK
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .background(
                        Cream,
                        RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = gambarCoffee(coffee.nama),
                    fontSize = 48.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                coffee.nama,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = Brown
            )

            Text(
                "Rp ${"%,.0f".format(coffee.harga)}",
                color = LightBrown,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onAddCart,
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(5.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Brown
                ),
                shape = RoundedCornerShape(9.dp)
            ) {
                Text(
                    "+ Pesan",
                    fontSize = 11.sp
                )
            }
        }
    }
}