package com.example.newscompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.newscompose.ui.navigation.SetUpRootNav
import com.example.newscompose.ui.utill.theme.NewsComposeTheme
import com.example.newscompose.ui.utill.theme.SystemBarColorChanger
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsComposeTheme {
                SystemBarColorChanger()
                val navController = rememberNavController()
                SetUpRootNav(navHostController = navController)
            }
        }
    }
}
