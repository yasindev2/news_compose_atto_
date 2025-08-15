package com.example.newscompose.core.repository

import com.example.newscompose.core.constants.API_TOKEN
import com.example.newscompose.core.model.Article
import com.example.newscompose.core.service.HomeService
import javax.inject.Inject

class HomeRepository @Inject constructor(private val homeService: HomeService) {
    suspend fun getAllArticle(): List<Article> = homeService.getAllNews(API_TOKEN)


}