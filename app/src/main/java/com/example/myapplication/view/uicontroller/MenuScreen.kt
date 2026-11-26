
package com.example.myapplication.view.uicontroller

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.Coffee

private val MenuBrown = Color(0xFF5D3825)
private val MenuCream = Color(0xFFF7F0E5)
private val MenuLightBrown = Color(0xFF9B6B4A)

@Composable
fun MenuScreen(
    menu: List<Coffee> = emptyList(),
    onAddCart: (Coffee) -> Unit = {}
) {
    var search by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Semua") }

    val categories = listOf(
        "Semua",
        "Coffee",
        "Non Coffee",
        "Snack"
    )

    val filteredMenu = menu.filter { coffee ->
        val matchSearch = coffee.nama.contains(
            search,
            ignoreCase = true
        )

        val matchCategory = when (selectedCategory) {
            "Semua" -> true
            "Coffee" -> coffee.kategoriId == 1
            "Non Coffee" -> coffee.kategoriId == 2
            "Snack" -> coffee.kategoriId == 3
            else -> true
        }

        matchSearch && matchCategory
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MenuCream)
            .padding(18.dp)
    ) {
        Text(
            text = "Menu KopiLokal ☕",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = MenuBrown
        )

        Text(
            text = "Temukan minuman favoritmu",
            fontSize = 13.sp,
            color = MenuLightBrown
        )

        Spacer(modifier = Modifier.height(20.dp))

        // PENCARIAN MENU
        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Cari nama kopi...")
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Kategori",
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = MenuBrown
        )

        Spacer(modifier = Modifier.height(10.dp))

        // FILTER KATEGORI
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { category ->
                FilterChip(
                    selected = selectedCategory == category,
                    onClick = {
                        selectedCategory = category
                    },
                    label = {
                        Text(category)
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MenuBrown,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Daftar Menu (${filteredMenu.size})",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = MenuBrown
        )

        Spacer(modifier = Modifier.height(12.dp))

        // DAFTAR PRODUK
        if (filteredMenu.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Menu tidak ditemukan ☕",
                    color = MenuLightBrown
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(13.dp)
            ) {
                items(filteredMenu) { coffee ->
                    MenuCoffeeCard(
                        coffee = coffee,
                        onAddCart = {
                            onAddCart(coffee)
                        }
                    )
                }
            }
        }
    }
}

// GAMBAR SESUAI NAMA PRODUK
fun gambarMenuCoffee(nama: String): String {
    return when {
        nama.contains("gula aren", ignoreCase = true) -> "☕"
        nama.contains("americano", ignoreCase = true) -> "🥤"
        nama.contains("matcha", ignoreCase = true) -> "🍵"
        nama.contains("chocolate", ignoreCase = true) -> "🍫"
        nama.contains("croissant", ignoreCase = true) -> "🥐"
        else -> "☕"
    }
}

// KARTU PRODUK
@Composable
fun MenuCoffeeCard(
    coffee: Coffee,
    onAddCart: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(17.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // GAMBAR PRODUK
            Box(
                modifier = Modifier
                    .size(85.dp)
                    .background(
                        MenuCream,
                        RoundedCornerShape(13.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = gambarMenuCoffee(coffee.nama),
                    fontSize = 38.sp
                )
            }

            Spacer(modifier = Modifier.width(13.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = coffee.nama,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MenuBrown
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = coffee.deskripsi,
                    fontSize = 11.sp,
                    color = Color.Gray,
                    maxLines = 2
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Rp ${"%,.0f".format(coffee.harga)}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MenuLightBrown
                )

                Text(
                    text = "Stok: ${coffee.stok}",
                    fontSize = 11.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(7.dp))

                Button(
                    onClick = onAddCart,
                    enabled = coffee.stok > 0,
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MenuBrown
                    ),
                    shape = RoundedCornerShape(9.dp)
                ) {
                    Text(
                        if (coffee.stok > 0) "+ Pesan"
                        else "Stok Habis",
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}
