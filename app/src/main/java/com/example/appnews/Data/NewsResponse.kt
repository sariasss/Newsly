package com.example.appnews.Data

data class NewsResponse(
    val totalArticles: Int,
    val articles: List<Article>
)