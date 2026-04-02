package com.example.domain.repository

import androidx.paging.PagingData
import com.example.domain.model.News
import kotlinx.coroutines.flow.Flow

interface NewsRepository {

    fun getAllNews(): Flow<PagingData<News>>

    suspend fun createNews(news: News): Result<News>

    suspend fun fetchNewsByCategory(category: String)

    fun searchNews(query: String): Flow<PagingData<News>>

    fun getNewsByCategory(category: String): Flow<PagingData<News>>

    suspend fun hasNewsInCategory(categoryName: String): Boolean

}