package com.example.newscompose.ui.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.newscompose.ui.screen.detail.DetailScreen
import com.example.newscompose.ui.screen.home.HomeScreen
import com.example.newscompose.ui.screen.splash.SplashScreen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun SetUpRootNav(navHostController: NavHostController) {

    NavHost(
        navController = navHostController, startDestination = SplashScreen
    ) {
        composable<SplashScreen> {
            SplashScreen(navHostController = navHostController)
        }

        composable<HomeScreen> {
            HomeScreen(navHostController = navHostController)
        }

        composable<DetailScreen> {
            DetailScreen(navHostController = navHostController)
        }
    }
}

