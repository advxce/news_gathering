package com.example.domain.usecase.news

import androidx.paging.PagingData
import com.example.domain.model.News
import com.example.domain.repository.NewsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn

class SearchNewsUseCase(
    private val newsRepository: NewsRepository
) {
    operator fun invoke(query: String): Flow<PagingData<News>> {
        return newsRepository.searchNews(query).flowOn(Dispatchers.IO)
    }
}