package com.example.domain.usecase.news

import androidx.paging.PagingData
import com.example.domain.model.News
import com.example.domain.repository.NewsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class GetNewsByCategoryUseCase(
    private val newsRepository: NewsRepository,
) {
    operator fun invoke(categoryName: String): Flow<PagingData<News>> {
        return flow {
//            // Проверяем, есть ли новости в БД для этой категории
//            val hasNews = newsRepository.hasNewsInCategory(categoryName)
//
//            if (!hasNews) {
//                // Если нет новостей, загружаем из API
            newsRepository.fetchNewsByCategory(categoryName)
//            }

            // Возвращаем поток новостей из БД
            emitAll(newsRepository.getNewsByCategory(categoryName).flowOn(Dispatchers.IO))
        }.flowOn(Dispatchers.IO)
    }
}