package com.example.appnews.Screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appnews.Components.MyTopBar

data class Categoria(
    val nombre: String,
    val valor: String,
    val subtitulo: String,
    val color: Color,
    val colorTexto: Color
)

@Composable
fun Buscador(onCategoryClick: (String) -> Unit) {

    val categorias = listOf(
        Categoria("General",        "general",       "Todo el mundo",    Color(0xFFFCE4EC), Color(0xFF880E4F)),
        Categoria("Tecnología",     "technology",    "Innovación",       Color(0xFFF3E5F5), Color(0xFF4A148C)),
        Categoria("Mundo",          "world",         "Internacional",    Color(0xFFE3F2FD), Color(0xFF0D47A1)),
        Categoria("Negocios",       "business",      "Economía",         Color(0xFFFFF3E0), Color(0xFFE65100)),
        Categoria("Entretenimiento","entertainment", "Cultura y ocio",   Color(0xFFFCE4EC), Color(0xFF880E4F)),
        Categoria("Deportes",       "sports",        "Resultados",       Color(0xFFE8F5E9), Color(0xFF1B5E20)),
        Categoria("Ciencia",        "science",       "Descubrimientos",  Color(0xFFE0F2F1), Color(0xFF004D40)),
        Categoria("Salud",          "health",        "Bienestar",        Color(0xFFF9FBE7), Color(0xFF33691E)),
    )

    Column(modifier = Modifier.fillMaxSize()) {
        MyTopBar(title = "Descubre")

        Text(
            text = "CATEGORÍAS",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            letterSpacing = 0.1.sp,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 4.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(categorias) { _, cat ->
                Card(
                    modifier = Modifier
                        .height(90.dp)
                        .clickable { onCategoryClick(cat.valor) },
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = cat.color),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(14.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(
                                text = cat.nombre,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = cat.colorTexto
                            )
                            Text(
                                text = cat.subtitulo,
                                style = MaterialTheme.typography.labelSmall,
                                color = cat.colorTexto.copy(alpha = 0.65f)
                            )
                        }
                    }
                }
            }
        }
    }
}