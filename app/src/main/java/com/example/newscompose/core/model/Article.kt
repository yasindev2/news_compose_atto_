package com.example.newscompose.core.model


import com.google.gson.annotations.SerializedName

data class Article(
    val categories: List<String>,
    val description: String,
    @SerializedName("image_url")
    val imageUrl: String,
    val keywords: String,
    val language: String,
    @SerializedName("published_at")
    val publishedAt: String,
    @SerializedName("relevance_score")
    val relevanceScore: Any?,
    val snippet: String,
    val source: String,
    val title: String,
    val url: String,
    val uuid: String
)