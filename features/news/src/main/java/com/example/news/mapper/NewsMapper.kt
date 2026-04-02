package com.example.news.mapper

import com.example.domain.model.Category
import com.example.domain.model.News
import com.example.domain.usecase.categories.GetCategoryByIdUseCase
import com.example.domain.usecase.categories.GetCategoryByNameUseCase
import com.example.news.model.NewsUi
import javax.inject.Inject

class NewsMapper @Inject constructor(
    private val getCategoryByIdUseCase: GetCategoryByIdUseCase,
    private val getCategoryByNameUseCase: GetCategoryByNameUseCase
){
    suspend fun toUi(news: News): NewsUi {
        val category = getCategoryByIdUseCase(news.categoryId?: 1)
            ?: Category(id = -1, name = "Unknown", description = null)
        return NewsUi(
            id = news.id,
            title = news.title,
            content = news.content,
            publishedAt = news.publishedAt,
            sourceId = news.sourceId,
            categoryName = category.name,
            authorId = news.authorId,
            image = news.image
        )
    }

    suspend fun toDomain(newsUi: NewsUi): News {
        val category = getCategoryByNameUseCase(newsUi.categoryName)
            ?: Category(id = -1, name = newsUi.categoryName,description = null)
        return News(
            id = newsUi.id,
            title = newsUi.title,
            content = newsUi.content,
            publishedAt = newsUi.publishedAt,
            sourceId = newsUi.sourceId,
            categoryId = category.id,
            authorId = newsUi.authorId,
            image = newsUi.image
        )
    }

}


