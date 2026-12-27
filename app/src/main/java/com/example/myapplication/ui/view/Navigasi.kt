package com.example.myapplication.ui.view

import android.app.Application
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.myapplication.network.TokenManager
import com.example.myapplication.viewmodel.AuthViewModel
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

    val context = LocalContext.current.applicationContext
    val application = context as Application

    val authViewModel = remember {
        AuthViewModel(TokenManager(context))
    }

    val coffeeViewModel = remember {
        CoffeeViewModel(application)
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

            // LOGIN
            composable(Halaman.LOGIN) {
                LoginScreen(
                    pesanError = authViewModel.pesanError.value,
                    isLoading = authViewModel.isLoading.value,
                    onLogin = { email, password ->
                        authViewModel.login(
                            email = email,
                            password = password
                        ) {
                            navController.navigate(Halaman.HOME) {
                                popUpTo(Halaman.LOGIN) {
                                    inclusive = true
                                }
                            }
                        }
                    },
                    onRegister = {
                        navController.navigate(Halaman.REGISTER)
                    }
                )
            }

            // REGISTER
            composable(Halaman.REGISTER) {
                RegisterScreen(
                    pesanError = authViewModel.pesanError.value,
                    isLoading = authViewModel.isLoading.value,
                    onRegister = { nama, email, password ->
                        authViewModel.register(
                            nama = nama,
                            email = email,
                            password = password
                        ) {
                            navController.navigate(Halaman.HOME) {
                                popUpTo(Halaman.REGISTER) {
                                    inclusive = true
                                }
                            }
                        }
                    },
                    onLogin = {
                        navController.popBackStack()
                    }
                )
            }

            // HOME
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

            // MENU
            composable(Halaman.MENU) {
                MenuScreen(
                    menu = coffeeViewModel.daftarCoffee,
                    isAdmin = authViewModel.userAktif.value?.role == "ADMIN",
                    onAddCart = { coffee ->
                        pesananViewModel.tambahPesanan(coffee)
                        navController.navigate(Halaman.PESANAN)
                    },
                    onDelete = { coffee ->
                        coffeeViewModel.hapusCoffee(coffee.id)
                    }
                )
            }

            // PESANAN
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

            // RIWAYAT
            composable(Halaman.RIWAYAT) {
                RiwayatPesananScreen(
                    daftarPesanan = pesananViewModel.riwayatPesanan
                )
            }

            // PROFIL
            composable(Halaman.PROFIL) {
                ProfilScreen(
                    onLogout = {
                        authViewModel.logout()

                        navController.navigate(Halaman.LOGIN) {
                            popUpTo(Halaman.HOME) {
                                inclusive = true
                            }
                        }
                    }
                )
            }

            // ADMIN
            composable(Halaman.ADMIN) {
                AdminScreen(
                    totalMenu = coffeeViewModel.daftarCoffee.size
                )
            }
        }
    }
}