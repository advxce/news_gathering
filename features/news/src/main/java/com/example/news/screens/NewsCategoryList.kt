package com.example.news.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.toLowerCase
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.news.ui.AccentOrange
import com.example.news.ui.TextDark


@Composable
fun NewsCategoryList(
    selectedCategory: String,
    onCategorySelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val categories = listOf("all", "technology", "sport", "business", "health", "science", "general")
    val displayNames = mapOf(
        "all" to "🔥 Всё",
        "technology" to "💻 Технологии",
        "sport" to "⚽ Спорт",
        "business" to "📈 Бизнес",
        "health" to "❤️ Здоровье",
        "science" to "🔬 Наука",
        "general" to "🌍 Общее"
    )

    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(categories) { category ->
            val isSelected = selectedCategory == category
            Surface(
                shape = RoundedCornerShape(32.dp),
                color = if (isSelected) AccentOrange else Color.White,
                shadowElevation = if (isSelected) 4.dp else 1.dp,
                tonalElevation = 0.dp,
                modifier = Modifier.clickable { onCategorySelected(category) }
            ) {
                Text(
                    text = displayNames[category] ?: category,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    color = if (isSelected) Color.White else TextDark,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    fontSize = 14.sp
                )
            }
        }
    }
}