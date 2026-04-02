package com.example.domain.usecase.news

import androidx.paging.PagingData
import com.example.domain.model.News
import com.example.domain.repository.NewsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class GetNewsByCategoryUseCase(
    private val newsRepository: NewsRepository,
) {
    operator fun invoke(categoryName: String): Flow<PagingData<News>> {
        return flow {
            // Загружаем новости из API если нужно
            try {
                newsRepository.fetchNewsByCategory(categoryName)
            } catch (e: Exception) {
                // Логируем ошибку, но не прерываем поток
                // Пользователь увидит ошибку в PagingData
                e.printStackTrace()
            }

            // Возвращаем поток новостей из БД (даже если API не ответил)
            emitAll(newsRepository.getNewsByCategory(categoryName))
        }.flowOn(Dispatchers.IO)
            .catch { e ->
                // Обрабатываем ошибки и эмитим пустой PagingData
                emit(PagingData.empty())
            }
    }
}