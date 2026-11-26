
package com.example.myapplication.view.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.myapplication.viewmodel.CoffeeViewModel
import com.example.myapplication.viewmodel.PesananViewModel

object Halaman {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val HOME = "home"
    const val MENU = "menu"
    const val PESANAN = "pesanan"
    const val RIWAYAT = "riwayat"
    const val PROFIL = "profil"
    const val ADMIN = "admin"
}

@Composable
fun Navigasi() {

    val navController = rememberNavController()

    val coffeeViewModel = remember {
        CoffeeViewModel()
    }

    val pesananViewModel = remember {
        PesananViewModel()
    }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val halamanBawah = listOf(
        Halaman.HOME,
        Halaman.MENU,
        Halaman.PESANAN,
        Halaman.RIWAYAT,
        Halaman.PROFIL
    )

    Scaffold(
        bottomBar = {
            if (currentRoute in halamanBawah) {
                NavigationBar {

                    val menuBawah = listOf(
                        Triple(Halaman.HOME, "⌂", "Beranda"),
                        Triple(Halaman.MENU, "☕", "Menu"),
                        Triple(Halaman.PESANAN, "🛒", "Pesanan"),
                        Triple(Halaman.RIWAYAT, "📋", "Riwayat"),
                        Triple(Halaman.PROFIL, "👤", "Profil")
                    )

                    menuBawah.forEach { (route, simbol, nama) ->

                        NavigationBarItem(
                            selected = currentRoute == route,
                            onClick = {
                                navController.navigate(route) {
                                    launchSingleTop = true
                                    popUpTo(Halaman.HOME) {
                                        saveState = true
                                    }
                                    restoreState = true
                                }
                            },
                            icon = {
                                Text(simbol)
                            },
                            label = {
                                Text(nama)
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Halaman.LOGIN,
            modifier = Modifier.padding(innerPadding)
        ) {

            composable(Halaman.LOGIN) {
                LoginScreen(
                    onLogin = { _, _ ->
                        navController.navigate(Halaman.HOME) {
                            popUpTo(Halaman.LOGIN) {
                                inclusive = true
                            }
                        }
                    },
                    onRegister = {
                        navController.navigate(Halaman.REGISTER)
                    }
                )
            }

            composable(Halaman.REGISTER) {
                RegisterScreen(
                    onRegister = { _, _, _ ->
                        navController.navigate(Halaman.HOME) {
                            popUpTo(Halaman.REGISTER) {
                                inclusive = true
                            }
                        }
                    },
                    onLogin = {
                        navController.popBackStack()
                    }
                )
            }

            composable(Halaman.HOME) {
                HomeScreen(
                    menu = coffeeViewModel.daftarCoffee,
                    onSeeMenu = {
                        navController.navigate(Halaman.MENU)
                    },
                    onAddCart = { coffee ->
                        pesananViewModel.tambahPesanan(coffee)
                        navController.navigate(Halaman.PESANAN)
                    },
                    onProfile = {
                        navController.navigate(Halaman.PROFIL)
                    }
                )
            }

            composable(Halaman.MENU) {
                MenuScreen(
                    menu = coffeeViewModel.daftarCoffee,
                    onAddCart = { coffee ->
                        pesananViewModel.tambahPesanan(coffee)
                        navController.navigate(Halaman.PESANAN)
                    }
                )
            }

            composable(Halaman.PESANAN) {
                PesananScreen(
                    cartItems = pesananViewModel.keranjang,
                    onAddItem = { coffee ->
                        pesananViewModel.tambahPesanan(coffee)
                    },
                    onRemoveItem = { coffee ->
                        pesananViewModel.hapusPesanan(coffee)
                    },
                    onCheckout = {
                        pesananViewModel.checkout()
                    }
                )
            }

            composable(Halaman.RIWAYAT) {
                RiwayatPesananScreen(
                    daftarPesanan = pesananViewModel.riwayatPesanan
                )
            }

            composable(Halaman.PROFIL) {
                ProfilScreen(
                    onLogout = {
                        navController.navigate(Halaman.LOGIN) {
                            popUpTo(Halaman.HOME) {
                                inclusive = true
                            }
                        }
                    }
                )
            }

            composable(Halaman.ADMIN) {
                AdminScreen(
                    totalMenu = coffeeViewModel.daftarCoffee.size
                )
            }
        }
    }
}
