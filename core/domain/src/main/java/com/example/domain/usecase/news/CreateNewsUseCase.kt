package com.example.domain.usecase.news

import com.example.domain.model.News
import com.example.domain.repository.NewsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class CreateNewsUseCase(
    private val newsRepository: NewsRepository
) {
    suspend operator fun invoke(news: News): Result<News> = withContext(Dispatchers.IO) {
        val createdNews = news.copy(publishedAt = formatter())
        return@withContext newsRepository.createNews(createdNews)
    }

    private fun formatter(): String{
        val data = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
            .apply { timeZone = TimeZone.getTimeZone("UTC") }
            .format(Date(System.currentTimeMillis()))

        return data
    }
}