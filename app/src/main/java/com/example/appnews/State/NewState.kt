package com.example.appnews.State

import com.example.appnews.Data.Article

data class NewsState(
    val isLoading: Boolean = false,
    val articles: List<Article> = listOf(),
    val error: String? = null
)