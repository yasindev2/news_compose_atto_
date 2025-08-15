package com.example.newscompose.ui.screen.detail

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import com.example.newscompose.R
import com.example.newscompose.ui.utill.custom_components.CustomTopAppBar
import com.example.newscompose.ui.utill.custom_components.formatDate

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DetailScreen(
    modifier: Modifier = Modifier,
    navHostController: NavHostController
) {
    Scaffold(
        topBar = {
            CustomTopAppBar(
                title = "Detail News",
                onNavIconClicked = {
                    navHostController.navigateUp()
                },
                icon = painterResource(R.drawable.ic_back),
            )
        }) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(it)
        ) {
            NewsDetailContent()
        }
    }

}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NewsDetailContent(
    modifier: Modifier = Modifier,
    title: String = "Survival Horror Game Eternal Evil Launches May 30 for PS5 and Xbox Series X",
    description: String = "Publisher Axyos Games and developer Honor Games announced the upcoming launch...",
    imageUrl: String = "https://www.vgchartz.com/articles_media/images/survival-horror-game-eternal-evil-launches-may-30-for-ps5-and-xbox-series-xs-523469_condensed.jpg",
    publishedAt: String = "2025-04-28T17:41:43.000000Z",
    source: String = "vgchartz.com",
    category: String = "tech"
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(RoundedCornerShape(16.dp))
        )

        Spacer(modifier = modifier.height(16.dp))

        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = modifier.height(8.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.DateRange,
                contentDescription = null,
                tint = Color.Gray,
                modifier = modifier.size(18.dp)
            )
            Text(text = formatDate(publishedAt), style = MaterialTheme.typography.bodySmall)

            Icon(
                Icons.Default.Info,
                contentDescription = null,
                tint = Color.Gray,
                modifier = modifier.size(18.dp)
            )
            Text(text = source, style = MaterialTheme.typography.bodySmall)
        }

        Spacer(modifier = modifier.height(12.dp))

        AssistChip(
            onClick = {},
            label = { Text(text = category.uppercase()) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = null
                )
            },
            colors = AssistChipDefaults.assistChipColors(
                containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                labelColor = MaterialTheme.colorScheme.primary
            )
        )

        Spacer(modifier = modifier.height(16.dp))

        Text(
            text = description,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

//        Spacer(modifier = modifier.height(24.dp))
//
//        Button(
//            onClick = {
//                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.vgchartz.com/article/464553/survival-horror-game-eternal-evil-launches-may-30-for-ps5-and-xbox-series-xs/"))
//                ContextCompat.startActivity(LocalContext.current, intent, null)
//            },
//            modifier = modifier.align(Alignment.CenterHorizontally)
//        ) {
//            Icon(Icons.Default.OpenInBrowser, contentDescription = null)
//            Spacer(modifier.width(8.dp))
//            Text(text = "Read Full Article")
//        }
    }
}
