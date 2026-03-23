package com.example.domain.repository

import com.example.domain.model.News
import kotlinx.coroutines.flow.Flow

interface NewsRepository {

    fun getAllNews(): Flow<List<News>>

    suspend fun createNews(news: News): News

    fun getNewsByCategoryName(categoryName: String): Flow<List<News>>

    fun searchNewsByTitle(title: String): Flow<List<News>>
}