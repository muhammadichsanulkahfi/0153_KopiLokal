package com.example.myapplication.network

import android.content.Context

class TokenManager(context: Context) {

    private val preferences = context.getSharedPreferences(
        "kopilokal_session",
        Context.MODE_PRIVATE
    )

    fun saveTokens(accessToken: String, refreshToken: String) {
        preferences.edit()
            .putString("access_token", accessToken)
            .putString("refresh_token", refreshToken)
            .apply()
    }

    fun getAccessToken(): String? {
        return preferences.getString("access_token", null)
    }

    fun getRefreshToken(): String? {
        return preferences.getString("refresh_token", null)
    }

    fun clearTokens() {
        preferences.edit().clear().apply()
    }
}