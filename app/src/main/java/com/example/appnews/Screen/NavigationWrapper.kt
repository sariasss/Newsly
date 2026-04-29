package com.example.appnews.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.appnews.ViewModel.NewsViewModel

@Composable
fun NavigationWrapper(
    modifier: Modifier = Modifier,
    viewModel: NewsViewModel = viewModel()
) {
    val navController = rememberNavController()

    Column(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.weight(1f)) {
            NavHost(
                navController = navController,
                startDestination = AppDestinations.Inicio.route
            ) {
                composable(route = AppDestinations.Inicio.route) {
                    Inicio(
                        state = viewModel.state,
                        onNavigateToBuscador = {
                            navController.navigate(AppDestinations.Buscador.route)
                        },
                        onNavigateToDetalle = { noticia ->
                            viewModel.selectArticle(noticia)
                            navController.navigate(AppDestinations.Detalle.createRoute(noticia.title))
                        }
                    )
                }

                composable(route = AppDestinations.Buscador.route) {
                    Buscador(
                        onCategoryClick = { categoria ->
                            viewModel.fetchNewsByCategory(categoria)
                            navController.navigate(AppDestinations.Listado.createRoute(categoria))
                        }
                    )
                }

                composable(
                    route = AppDestinations.Listado.route,
                    arguments = listOf(navArgument("category") { type = NavType.StringType })
                ) { backStackEntry ->
                    val categoryName = backStackEntry.arguments?.getString("category").orEmpty()
                    Listado(
                        categoryTitle = categoryName,
                        state = viewModel.state,
                        onNavigateToDetalle = { noticia ->
                            viewModel.selectArticle(noticia)
                            navController.navigate(AppDestinations.Detalle.createRoute(noticia.title))
                        },
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(
                    route = AppDestinations.Detalle.route,
                    arguments = listOf(
                        navArgument("title") {
                            type = NavType.StringType
                            nullable = false
                        }
                    )
                ) {
                    val article = viewModel.selectedArticle
                    if (article != null) {
                        Detalle(
                            article = article,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }

        // FOOTER
        Surface(
            modifier = Modifier.fillMaxWidth(),
            tonalElevation = 8.dp,
            color = MaterialTheme.colorScheme.primary
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {
                    navController.navigate(AppDestinations.Inicio.route) {
                        popUpTo(AppDestinations.Inicio.route) { saveState = true }
                        launchSingleTop = true
                    }
                }) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Home, contentDescription = null, tint = Color.White)
                    }
                }

                IconButton(onClick = {
                    navController.navigate(AppDestinations.Buscador.route) {
                        launchSingleTop = true
                    }
                }) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Search, contentDescription = null, tint = Color.White)
                    }
                }
            }
        }
    }
}