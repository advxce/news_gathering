package com.example.news.screens

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.news.states.NewsAction
import com.example.news.ui.AccentOrange
import com.example.news.ui.CardWhite
import com.example.news.ui.DeepBlue
import com.example.news.ui.TextLight
import com.example.news.viewModel.NewsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsTopAppBar(
    currentCategory: String?,
    onNavigateToCreate: () -> Unit,
    viewModel: NewsViewModel,
    searchQuery: String,
    modifier: Modifier = Modifier
){

    var showSearchBar by remember { mutableStateOf(false) }

    if (showSearchBar) {
        TopAppBar(
            title = {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { viewModel.onAction(NewsAction.Search(it)) },
                    placeholder = { Text("Поиск новостей...", color = TextLight) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = CircleShape,
                    textStyle = MaterialTheme.typography.bodyLarge.copy(
                        color = Color.White
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AccentOrange,
                        unfocusedBorderColor = TextLight,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                    )
                )
            },
            navigationIcon = {
                IconButton(onClick = {
                    viewModel.onAction(NewsAction.ClearSearch)
                    showSearchBar = false
                }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Назад", tint = AccentOrange)
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepBlue)
        )
    } else {
        TopAppBar(
            title = {
                Text(
                    text = if (currentCategory != null) "📰 $currentCategory" else "📰 NewsWave",
                    color = CardWhite,
                    style = MaterialTheme.typography.titleLarge
                )
            },
            actions = {
                IconButton(onClick = { showSearchBar = true }) {
                    Icon(Icons.Default.Search, contentDescription = "Поиск", tint = CardWhite)
                }
                IconButton(onClick = onNavigateToCreate) {
                    Icon(Icons.Default.Add, contentDescription = "Создать", tint = AccentOrange)
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepBlue)
        )
    }
}