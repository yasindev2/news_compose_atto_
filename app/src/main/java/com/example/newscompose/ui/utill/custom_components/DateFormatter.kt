package com.example.newscompose.ui.utill.custom_components

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
fun formatDate(publishedAt: String): String {
    return try {
        val parsed = OffsetDateTime.parse(publishedAt)
        val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm")
        parsed.format(formatter)
    } catch (e: Exception) {
        publishedAt
    }
}