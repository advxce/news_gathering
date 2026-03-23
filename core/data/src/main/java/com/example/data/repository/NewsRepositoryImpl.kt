package com.example.data.repository

import android.util.Log
import com.example.data.dao.NewsDao
import com.example.data.entity.NewsEntity
import com.example.data.mapper.toDTO
import com.example.data.mapper.toDomain
import com.example.data.mapper.toEntity
import com.example.domain.model.News
import com.example.domain.repository.NewsRepository
import com.example.network.api.NewsApi
import com.example.network.utils.NetworkChecker
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(
    private val newsDao: NewsDao,
    private val newsApi: NewsApi,
    private val networkChecker: NetworkChecker
) : NewsRepository {

    override fun getAllNews(): Flow<List<News>> {
        return flow {
            val localFlowNews = newsDao.getAllNews().map { it.map { it.toDomain() } }
            emitAll(localFlowNews)
            if (networkChecker.hasInternetConnection()) {
                try {
                    val response = newsApi.getAllNews()
                    if (response.isSuccessful) {
                        response.body()?.let { newsDto ->
                            val result = newsDto.map { it.toEntity() }
                            newsDao.insertNews(result)
                        }
                    }
                } catch (e: Exception) {
                    Log.e("REPO", "Error refreshing news", e)
                }
            }

        }
    }

    override suspend fun createNews(news: News): News {
        if (!networkChecker.hasInternetConnection()) {
            throw IOException("No internet connection")
        }
        val remoteNews = news.toEntity()
        val response = newsApi.createNews(remoteNews.toDTO())
        if (!response.isSuccessful) {
            throw IOException("No answer from server")
        }

        val createdNews = response.body()
            ?: throw IllegalStateException("Server returned empty body with success code")

        newsDao.createNews(createdNews.toEntity())
        val localNews = createdNews.toEntity()
        return localNews.toDomain()
    }


    override fun getNewsByCategoryName(categoryName: String): Flow<List<News>> {
        return flow {
            val localFlowNews =
                newsDao.getNewsByCategoryName(categoryName).map { it.map { it.toDomain() } }
            emitAll(localFlowNews)
            if (networkChecker.hasInternetConnection()) {
                try {
                    val response = newsApi.getNewsByCategory(categoryName)
                    if (response.isSuccessful) {
                        response.body()?.let { newsDtoList ->
                            val result = newsDtoList.map { it.toEntity() }
                            newsDao.insertNews(result)
                        }
                    }
                } catch (e: Exception) {
                    Log.e("REPO", "Error refreshing news", e)
                }
            }

        }
    }

    override fun searchNewsByTitle(title: String): Flow<List<News>> {
        return newsDao.searchNewsByTitle(title).map { it.map { it.toDomain() } }
    }

}