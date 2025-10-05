package com.myapplication

import MainScreen
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import com.example.db.appContext

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // مقداردهی به کانتکست برای SQLDelight
        appContext = applicationContext

        // ست‌کردن UI
        setContent {
            MainScreen() // Composable که تو commonMain یا androidMain داری
        }
    }
}
