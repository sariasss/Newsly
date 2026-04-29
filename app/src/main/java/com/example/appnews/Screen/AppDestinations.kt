package com.example.appnews.Screen

import android.net.Uri

sealed class AppDestinations(val route: String) {
    data object Inicio : AppDestinations("inicio")
    data object Buscador : AppDestinations("buscador")
    data object Listado : AppDestinations("listado/{category}") {
        fun createRoute(category: String): String = "listado/$category"
    }
    data object Detalle : AppDestinations("detalle/{title}") {
        fun createRoute(title: String): String = "detalle/${Uri.encode(title)}"
    }
}