package com.example.newscompose.ui.utill.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import com.google.accompanist.systemuicontroller.rememberSystemUiController

@Composable
fun SystemBarColorChanger() {
    val systemUiController = rememberSystemUiController()

    if (isSystemInDarkTheme()) systemUiController.setSystemBarsColor(color = MainColor,darkIcons = false)
    else systemUiController.setSystemBarsColor(color = MainColor,darkIcons = false)
}