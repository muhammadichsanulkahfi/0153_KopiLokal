
package com.example.myapplication.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val CoffeeBrown = Color(0xFF5D3825)
private val CoffeeCream = Color(0xFFF7F0E5)
private val CoffeeLight = Color(0xFF9B6B4A)

@Composable
fun LoginScreen(
    onLogin: (String, String) -> Unit = { _, _ -> },
    onRegister: () -> Unit = {},
    pesanError: String = "",
    isLoading: Boolean = false
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    val emailValid = android.util.Patterns.EMAIL_ADDRESS
        .matcher(email.trim()).matches()

    val formValid = emailValid && password.isNotBlank()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CoffeeCream)
            .padding(25.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "☕",
            fontSize = 65.sp
        )

        Text(
            text = "KopiLokal",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = CoffeeBrown
        )

        Text(
            text = "Selamat Datang Kembali!",
            fontSize = 15.sp,
            color = CoffeeLight
        )

        Spacer(modifier = Modifier.height(35.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.padding(22.dp)
            ) {
                Text(
                    text = "Login Akun",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    color = CoffeeBrown
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text("Email", color = CoffeeBrown)

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("Masukkan email")
                    },
                    singleLine = true,
                    enabled = !isLoading,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email
                    ),
                    shape = RoundedCornerShape(12.dp),
                    isError = email.isNotBlank() && !emailValid
                )

                if (email.isNotBlank() && !emailValid) {
                    Text(
                        text = "Format email belum valid.",
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.height(15.dp))

                Text("Password", color = CoffeeBrown)

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("Masukkan password")
                    },
                    singleLine = true,
                    enabled = !isLoading,
                    visualTransformation =
                        if (showPassword)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),
                    trailingIcon = {
                        TextButton(
                            onClick = {
                                showPassword = !showPassword
                            },
                            enabled = !isLoading
                        ) {
                            Text(
                                if (showPassword) "Sembunyi"
                                else "Lihat",
                                color = CoffeeBrown
                            )
                        }
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password
                    ),
                    shape = RoundedCornerShape(12.dp)
                )

                if (pesanError.isNotBlank()) {
                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = pesanError,
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.height(25.dp))

                Button(
                    onClick = {
                        onLogin(email.trim(), password)
                    },
                    enabled = !isLoading && formValid,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CoffeeBrown,
                        disabledContainerColor = Color.LightGray
                    )
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(23.dp),
                            color = Color.White,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Text(
                            "LOGIN",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(15.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Belum punya akun?",
                        color = Color.Gray
                    )

                    TextButton(
                        onClick = onRegister,
                        enabled = !isLoading
                    ) {
                        Text(
                            "Daftar",
                            color = CoffeeBrown,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "KopiLokal - Rasa Lokal, Kualitas Istimewa",
            fontSize = 11.sp,
            color = CoffeeLight,
            textAlign = TextAlign.Center
        )
    }
}
