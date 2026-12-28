package com.example.myapplication.ui.view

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
    onAddCart: (Coffee) -> Unit = {},
    isAdmin: Boolean = false,
    onDelete: (Coffee) -> Unit = {}
) {
    var search by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Semua") }
    var coffeeToDelete by remember { mutableStateOf<Coffee?>(null) }

    val categories = listOf("Semua", "Coffee", "Non Coffee", "Snack")

    val filteredMenu = menu.filter { coffee ->
        val matchSearch = coffee.nama.contains(
            search.trim(),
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
            "Menu KopiLokal ☕",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = MenuBrown
        )

        Text(
            "Temukan minuman favoritmu",
            fontSize = 13.sp,
            color = MenuLightBrown
        )

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Cari nama kopi...") },
            singleLine = true,
            shape = RoundedCornerShape(14.dp)
        )

        Spacer(Modifier.height(16.dp))

        Text(
            "Kategori",
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = MenuBrown
        )

        Spacer(Modifier.height(10.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            categories.forEach { category ->
                FilterChip(
                    selected = selectedCategory == category,
                    onClick = { selectedCategory = category },
                    label = { Text(category) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MenuBrown,
                        selectedLabelColor = Color.White
                    )
                )
            }
        }

        Spacer(Modifier.height(18.dp))

        Text(
            "Daftar Menu (${filteredMenu.size})",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = MenuBrown
        )

        Spacer(Modifier.height(12.dp))

        if (filteredMenu.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Menu tidak ditemukan ☕",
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
                        isAdmin = isAdmin,
                        onAddCart = { onAddCart(coffee) },
                        onDelete = { coffeeToDelete = coffee }
                    )
                }
            }
        }
    }

    // Dialog konfirmasi hapus
    coffeeToDelete?.let { coffee ->
        AlertDialog(
            onDismissRequest = { coffeeToDelete = null },
            title = { Text("Hapus Menu?") },
            text = {
                Text("Apakah kamu yakin ingin menghapus ${coffee.nama}?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDelete(coffee)
                        coffeeToDelete = null
                    }
                ) {
                    Text("Hapus", color = Color.Red)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { coffeeToDelete = null }
                ) {
                    Text("Batal", color = MenuBrown)
                }
            }
        )
    }
}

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

@Composable
fun MenuCoffeeCard(
    coffee: Coffee,
    onAddCart: () -> Unit,
    isAdmin: Boolean = false,
    onDelete: () -> Unit = {}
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
                    gambarMenuCoffee(coffee.nama),
                    fontSize = 38.sp
                )
            }

            Spacer(Modifier.width(13.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    coffee.nama,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MenuBrown
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    coffee.deskripsi,
                    fontSize = 11.sp,
                    color = Color.Gray,
                    maxLines = 2
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    coffee.hargaFormat,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MenuLightBrown
                )
                Text(
                    if (coffee.tersedia) "Stok: ${coffee.stok}" else coffee.statusStok,
                    fontSize = 11.sp,
                    color = if (coffee.tersedia) Color.Gray else Color.Red
                )
                Spacer(Modifier.height(7.dp))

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
                        if (coffee.stok > 0) "+ Pesan" else "Stok Habis",
                        fontSize = 12.sp
                    )
                }

                if (isAdmin) {
                    Spacer(Modifier.height(5.dp))

                    OutlinedButton(
                        onClick = onDelete,
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(5.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = Color.Red
                        ),
                        shape = RoundedCornerShape(9.dp)
                    ) {
                        Text("Hapus Menu", fontSize = 12.sp)
                    }
                }
            }
        }
    }
}





if (filteredMenu.isEmpty()) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "☕",
                fontSize = 40.sp
            )

            Spacer(Modifier.height(8.dp))

            Text(
                if (search.isNotBlank()) {
                    "Menu '${search}' tidak ditemukan"
                } else {
                    "Belum ada menu tersedia"
                },
                color = MenuBrown,
                fontWeight = FontWeight.Bold
            )

            Text(
                "Coba kata kunci pencarian lainnya.",
                color = MenuLightBrown,
                fontSize = 12.sp
            )
        }
    }
} else {
    LazyColumn(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(13.dp)
    ) {
        items(filteredMenu) { coffee ->
            MenuCoffeeCard(
                coffee = coffee,
                isAdmin = isAdmin,
                onAddCart = { onAddCart(coffee) },
                onDelete = { coffeeToDelete = coffee }
            )
        }
    }
}