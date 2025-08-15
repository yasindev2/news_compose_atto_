package com.example.newscompose.ui.screen.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.newscompose.R
import com.example.newscompose.ui.navigation.DetailScreen
import com.example.newscompose.ui.utill.custom_components.CustomTopAppBar
import com.example.newscompose.ui.utill.custom_components.NewsListItem

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier, navHostController: NavHostController
) {
    Scaffold(
        topBar = {
            CustomTopAppBar(
                title = "News",
                onNavIconClicked = {

                },
                icon = painterResource(R.drawable.ic_news)
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                top = 20.dp, start = 10.dp, end = 10.dp
            ),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            userScrollEnabled = true,
        ) {
            items(count = 10, itemContent = {
                NewsListItem(onClick = {
                    navHostController.navigate(DetailScreen(newsId = 1))
                })
            })
        }
    }

}