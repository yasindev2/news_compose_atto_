package com.example.newscompose.core.service

import com.example.newscompose.core.model.Article
import retrofit2.http.GET
import retrofit2.http.Query

interface HomeService {

    @GET("v1/news/all")
    suspend fun getAllNews(@Query("token") apiToken:String): List<Article>

}