package com.example.appnews.Screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.appnews.Components.ErrorView
import com.example.appnews.Components.LoadingView
import com.example.appnews.Components.MyTopBar
import com.example.appnews.Components.NewsItem
import com.example.appnews.Data.Article
import com.example.appnews.State.NewsState

@Composable
fun Inicio(
    state: NewsState,
    onNavigateToBuscador: () -> Unit,
    onNavigateToDetalle: (Article) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        MyTopBar(title = "Newsly")

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp)
        ) {
            when {
                state.isLoading -> LoadingView()

                state.error != null -> ErrorView(state.error) {}

                state.articles.isEmpty() -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "No hay noticias disponibles",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                else -> {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        item {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 18.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Últimas noticias",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                Spacer(modifier = Modifier.weight(1f))
                                Text(
                                    text = "HOY",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    letterSpacing = androidx.compose.ui.unit.TextUnit(
                                        0.1f,
                                        androidx.compose.ui.unit.TextUnitType.Em
                                    )
                                )
                            }
                        }
                        items(state.articles) { noticia ->
                            NewsItem(noticia) { onNavigateToDetalle(noticia) }
                        }
                    }
                }
            }
        }
    }
}