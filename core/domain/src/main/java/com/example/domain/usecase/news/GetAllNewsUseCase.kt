package com.example.domain.usecase.news

import androidx.paging.PagingData
import com.example.domain.model.News
import com.example.domain.repository.NewsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn

class GetAllNewsUseCase(
    private val newsRepository: NewsRepository
) {

    operator fun invoke(): Flow<PagingData<News>> {
        return newsRepository.getAllNews().flowOn(Dispatchers.IO)
    }

}