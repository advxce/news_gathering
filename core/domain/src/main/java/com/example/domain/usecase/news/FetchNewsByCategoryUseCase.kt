package com.example.domain.usecase.news

import com.example.domain.repository.NewsRepository

class FetchNewsByCategoryUseCase(
    private val newsRepository: NewsRepository
) {

    suspend operator fun invoke(category: String): Result<Unit> {
        return try {
            newsRepository.fetchNewsByCategory(category)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

}