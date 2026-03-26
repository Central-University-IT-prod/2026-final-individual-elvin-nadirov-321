package com.imzontik.loanhub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.imzontik.designkit.theme.LoanHubTheme
import com.imzontik.loanhub.screens.AppScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            LoanHubTheme {
                AppScreen()
            }
        }
    }
}