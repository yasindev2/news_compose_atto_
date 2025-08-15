package com.example.newscompose.ui.screen.splash

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import com.example.newscompose.R
import com.example.newscompose.ui.navigation.HomeScreen
import com.example.newscompose.ui.navigation.SplashScreen
import com.example.newscompose.ui.utill.theme.MainColor
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(color = MainColor),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            modifier = modifier.size(100.dp),
            painter = painterResource(R.drawable.ic_news),
            contentDescription = null,
            tint = Color.White
        )
    }
    NavigateToHome(navHostController = navHostController)
}


@Composable
fun NavigateToHome(navHostController: NavHostController) {
    LaunchedEffect(key1 = Unit) {

        Log.d("TAGaa", "NavigateToHome: $SplashScreen")

        delay(2000)
        navHostController.navigate(HomeScreen){
            popUpTo(route = SplashScreen){
                inclusive = true
            }
        }
    }
}
