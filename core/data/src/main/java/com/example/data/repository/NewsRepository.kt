package com.example.data.repository

import android.util.Log
import com.example.data.dao.NewsDao
import com.example.data.entity.NewsEntity
import com.example.data.mapper.toDTO
import com.example.data.mapper.toEntity
import com.example.network.api.NewsApi
import com.example.network.utils.NetworkChecker
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import java.io.IOException
import java.lang.IllegalStateException
import javax.inject.Inject

class NewsRepository @Inject constructor(
    private val newsDao: NewsDao,
    private val newsApi: NewsApi,
    private val networkChecker: NetworkChecker
) {

    fun getAllNews(): Flow<List<NewsEntity>> {
        return flow {
            emitAll(newsDao.getAllNews())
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

    suspend fun createNews(newsEntity: NewsEntity): NewsEntity {
        if (!networkChecker.hasInternetConnection()) {
            throw IOException("No internet connection")
        }

        val response = newsApi.createNews(newsEntity.toDTO())
        if (!response.isSuccessful) {
            throw IOException("No answer from server")
        }

        val createdNews = response.body()
            ?: throw IllegalStateException("Server returned empty body with success code")

        newsDao.createNews(createdNews.toEntity())
        return createdNews.toEntity()
    }


    fun getNewsByCategoryName(categoryName: String): Flow<List<NewsEntity>>{
        return flow {

            emitAll(newsDao.getNewsByCategoryName(categoryName))
            if(networkChecker.hasInternetConnection()){
                try {
                    val response = newsApi.getNewsByCategory(categoryName)
                    if(response.isSuccessful){
                        response.body()?.let{ newsDtoList->
                            val result = newsDtoList.map { it.toEntity() }
                            newsDao.insertNews(result)
                        }
                    }
                } catch (e:Exception){
                    Log.e("REPO", "Error refreshing news", e)
                }
            }

        }
    }

}