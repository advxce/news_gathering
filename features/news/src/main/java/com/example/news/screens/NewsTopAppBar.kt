package com.example.news.screens

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.news.states.NewsAction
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
                    onValueChange = {query -> viewModel.onAction(NewsAction.Search(query = query)) },
                    placeholder = { Text("Search news...") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            },
            navigationIcon = {
                IconButton(onClick = {
                    viewModel.onAction(NewsAction.ClearSearch)
                    showSearchBar = false
                }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
            }
        )
    } else {
        TopAppBar(
            title = {
                Text(
                    text = if (currentCategory != null) "News - $currentCategory" else "News"
                )
            },
            actions = {
                IconButton(onClick = { showSearchBar = true }) {
                    Icon(Icons.Default.Search, contentDescription = "Search")
                }
                IconButton(onClick = onNavigateToCreate) {
                    Icon(Icons.Default.Add, contentDescription = "Create")
                }
            }
        )
    }
}