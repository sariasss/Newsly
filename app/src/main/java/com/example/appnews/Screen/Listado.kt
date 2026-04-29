package com.example.appnews.Screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.appnews.Components.ErrorView
import com.example.appnews.Components.LoadingView
import com.example.appnews.Components.MyTopBar
import com.example.appnews.Components.NewsItem
import com.example.appnews.Data.Article
import com.example.appnews.State.NewsState

@Composable
fun Listado(
    categoryTitle: String,
    state: NewsState,
    onNavigateToDetalle: (Article) -> Unit,
    onBack: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {

        Column(modifier = Modifier.fillMaxSize()) {
            MyTopBar(
                title = categoryTitle.replaceFirstChar { it.uppercase() },
                onBack = onBack
            )

            Column(modifier = Modifier.fillMaxSize()) {
                when {
                    state.isLoading -> {
                        LoadingView()
                    }
                    state.error != null -> {
                        ErrorView (message = state.error) {
                            onBack()
                        }
                    }

                    state.articles.isEmpty() -> {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                modifier = Modifier.size(64.dp),
                                tint = Color.Gray
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "No se han encontrado noticias en esta sección.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color.Gray
                            )
                        }
                    }

                    else -> {
                        LazyColumn (
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(bottom = 16.dp)
                        ) {
                            items(state.articles) { noticia ->
                                NewsItem (noticia) {
                                    onNavigateToDetalle(noticia)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}