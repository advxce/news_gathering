package com.example.data.repository

import android.util.Log
import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.data.dao.NewsDao
import com.example.data.entity.NewsEntity
import com.example.data.mapper.toDTO
import com.example.data.mapper.toDomain
import com.example.data.mapper.toEntity
import com.example.data.paging.NewsRemoteMediator
import com.example.domain.model.News
import com.example.domain.repository.NewsRepository
import com.example.network.api.NewsApi
import com.example.network.utils.NetworkChecker
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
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

    @OptIn(ExperimentalPagingApi::class)
    override fun getAllNews(): Flow<PagingData<News>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = true,
                initialLoadSize = 20
            ),
            remoteMediator = NewsRemoteMediator(
                newsDao = newsDao,
                newsApi = newsApi,
                networkChecker = networkChecker,
                category = null,
                searchQuery = null
            ),
            pagingSourceFactory = { newsDao.getNewsPagingSource() }
        ).flow.map { pagingData ->
            pagingData.map {
                println("news: $it")
                it.toDomain()
            }
        }
    }

    @OptIn(ExperimentalPagingApi::class)
    override fun getNewsByCategory(category: String): Flow<PagingData<News>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false,
                initialLoadSize = 20
            ),
            remoteMediator = NewsRemoteMediator(
                newsDao = newsDao,
                newsApi = newsApi,
                networkChecker = networkChecker,
                category = category,
                searchQuery = null
            ),
            pagingSourceFactory = { newsDao.getPagingSourceByCategoryName(category) }  // ← используем метод из DAO
        ).flow.map { pagingData ->
            pagingData.map { it.toDomain() }
        }.catch { e ->
            Log.e("REPO", "Error loading news by category: $category", e)
            emit(PagingData.empty())
        }
    }

    override suspend fun hasNewsInCategory(categoryName: String): Boolean {
        return newsDao.hasNewsByCategoryName(categoryName)
    }

    override fun searchNews(query: String): Flow<PagingData<News>> {
        if (query.isBlank()) {
            return emptyFlow()
        }

        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false,
                initialLoadSize = 20
            ),
            pagingSourceFactory = { newsDao.searchNewsByTitle(query) }
        ).flow.map { pagingData ->
            pagingData.map { it.toDomain() }
        }
    }

    private fun <T : Any> emptyFlow(): Flow<PagingData<T>> = kotlinx.coroutines.flow.flow {
        emit(PagingData.empty())
    }

    override suspend fun createNews(news: News): Result<News> {
        return try {
            if (!networkChecker.hasInternetConnection()) {
                return Result.failure(IOException("No internet connection"))
            }

            val remoteNews = news.toEntity()
            val response = newsApi.createNews(remoteNews.toDTO())

            if (!response.isSuccessful) {
                return Result.failure(IOException("Server error: ${response.code()}"))
            }

            val createdNews = response.body()
                ?: return Result.failure(IllegalStateException("Server returned empty body"))

            newsDao.createNews(createdNews.toEntity())
            val entityNews = createdNews.toEntity()
            Result.success(entityNews.toDomain())
        } catch (e: Exception) {
            Log.e("REPO", "Error creating news", e)
            Result.failure(e)
        }
    }


    override suspend fun fetchNewsByCategory(category: String) {
        try {
            if (!networkChecker.hasInternetConnection()) {
                Log.w("REPO", "No internet connection, skipping fetch for category: $category")
                return
            }
            val response = newsApi.fetchNewsByCategory(category)
            if (!response.isSuccessful) {
                throw Exception("Failed to fetch news for category $category: ${response.code()}")
            }
        } catch (e: Exception) {
            throw Exception("Network error: ${e.message}")
        }
    }

}