package com.example.appnews.ViewModel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewModelScope
import com.example.appnews.State.NewsState
import com.example.appnews.Data.ApiService
import com.example.appnews.Data.Article
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {
    var state by mutableStateOf(NewsState())
        private set
    var selectedArticle by mutableStateOf<Article?>(null)
        private set

    fun selectArticle(article: Article) {
        selectedArticle = article
    }

    init {
        fetchNews()
    }

    private fun fetchNews() {
        viewModelScope.launch {
            state = state.copy(isLoading = true)
            try {
                val apiService = ApiService.getInstance()
                val newsResponse = apiService.getTopNews()
                state = state.copy(
                    isLoading = false,
                    articles = newsResponse.articles
                )
            } catch (e: Exception) {
                state = state.copy(isLoading = false, error = e.message)
            }
        }
    }

    fun fetchNewsByCategory(category: String) {
        viewModelScope.launch {
            state = state.copy(isLoading = true, articles = listOf())
            try {
                val apiService = ApiService.getInstance()
                val newsResponse = apiService.getTopNews(category = category)
                state = state.copy(
                    isLoading = false,
                    articles = newsResponse.articles
                )
            } catch (e: Exception) {
                state = state.copy(isLoading = false, error = e.message)
            }
        }
    }
}