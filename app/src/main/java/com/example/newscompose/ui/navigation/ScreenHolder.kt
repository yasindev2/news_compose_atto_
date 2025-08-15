package com.example.newscompose.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
object SplashScreen

@Serializable
object HomeScreen

@Serializable
data class DetailScreen(
    val newsId: Int
)