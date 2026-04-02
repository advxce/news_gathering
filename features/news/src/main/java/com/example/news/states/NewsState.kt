package com.example.news.states

import androidx.paging.PagingData
import com.example.news.model.NewsUi
import kotlinx.coroutines.flow.Flow

interface NewsState {
    object Idle: NewsState
    object Loading: NewsState
    data class Success(val newsList: PagingData<NewsUi>): NewsState
    data class Error(val msg: String): NewsState
}