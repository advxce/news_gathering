package com.example.news.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.news.model.NewsUi
import com.example.news.states.NewsAction
import com.example.news.states.NewsEffect
import com.example.news.states.NewsState
import com.example.news.ui.AccentOrange
import com.example.news.ui.DeepBlue
import com.example.news.ui.SoftGray
import com.example.news.viewModel.NewsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsScreen(
    viewModel: NewsViewModel,
    onNavigateToDetails: (NewsUi) -> Unit,
    onNavigateToCreate: () -> Unit,
    modifier: Modifier = Modifier
) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val currentCategory by viewModel.currentCategory.collectAsState()
    val state by viewModel.state.collectAsState()
    val lazyPagingItems = viewModel.newsPagingData.collectAsLazyPagingItems()


    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is NewsEffect.NavigateToNewsDetail -> {
                    onNavigateToDetails(effect.news)
                }

                NewsEffect.NavigateToCreate -> {
                    onNavigateToCreate
                }

                is NewsEffect.ShowError -> {

                }
            }
        }
    }

    Scaffold(
        containerColor = SoftGray,
        topBar = {
            NewsTopAppBar(
                currentCategory = currentCategory,
                onNavigateToCreate = onNavigateToCreate,
                viewModel = viewModel,
                searchQuery = searchQuery
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Color.Gray
                )
                .padding(paddingValues)
        ) {
           NewsCategoryList(
                selectedCategory = currentCategory ?: "all",
                onCategorySelected = { category ->
                    if (category == "all") {
                        viewModel.onAction(NewsAction.SelectCategory(null))
                    } else {
                        viewModel.onAction(NewsAction.SelectCategory(category))
                    }
                },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
            )

            when (state) {
                NewsState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = AccentOrange)
                    }
                }
                is NewsState.Success -> {
                    NewsList(
                        newsPagingItems = lazyPagingItems,
                        onNewsClick = { viewModel.navigateToDetails(it) },
                    )
                }
                is NewsState.Error -> {
                    ErrorScreen(
                        message = (state as NewsState.Error).msg,
                        onRetry = { /* retry logic */ }
                    )
                }
                else -> {}
            }
        }
    }
}