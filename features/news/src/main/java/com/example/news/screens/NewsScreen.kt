package com.example.news.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.domain.model.News
import com.example.news.model.NewsUi
import com.example.news.states.NewsAction
import com.example.news.states.NewsEffect
import com.example.news.states.NewsState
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
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
            ) {


                when (state) {
                    NewsState.Loading -> {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    }

                    NewsState.Idle -> {

                    }

                    is NewsState.Success -> {
                        NewsList(
                            newsPagingItems = lazyPagingItems,
                            onNewsClick = { viewModel.navigateToDetails(it) },
                        )
                    }

                    is NewsState.Error -> {
                        ErrorScreen(
                            (state as NewsState.Error).msg,
                            onRetry = {

                            }
                        )
                    }
                }


            }
        }
    }
}



