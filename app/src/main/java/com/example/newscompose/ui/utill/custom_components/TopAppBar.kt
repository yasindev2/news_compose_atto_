package com.example.newscompose.ui.utill.custom_components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.newscompose.R
import com.example.newscompose.ui.utill.theme.MainColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopAppBar(
    modifier: Modifier = Modifier,
    title: String,
    onNavIconClicked: () -> Unit,
    icon: Painter
) {
    CenterAlignedTopAppBar(
        expandedHeight = 70.dp,
        title = {
            Text(text = title, color = Color.White)
        },
        navigationIcon = {
            IconButton(
                onClick = {
                    onNavIconClicked()
                }
            ) {
                Icon(
                    modifier = modifier.padding(all = 10.dp),
                    painter = icon,
                    contentDescription = null,
                    tint = Color.White
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = MainColor),
    )
}