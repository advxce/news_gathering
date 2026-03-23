package com.example.data.mapper

import com.example.data.entity.NewsEntity
import com.example.domain.model.News
import com.example.network.dto.news.NewsDTO

fun NewsDTO.toEntity() =
    NewsEntity(
        id = id ?: -1,
        title = title,
        content = content,
        publishedAt = publishedAt,
        sourceId = sourceId,
        categoryId = categoryId,
        authorId = authorId,
        image = image
    )
fun NewsEntity.toDTO() =
    NewsDTO(
        id = id,
        title = title,
        content = content,
        publishedAt = publishedAt,
        sourceId = sourceId,
        categoryId = categoryId,
        authorId = authorId,
        image = image
    )


fun NewsEntity.toDomain() =
    News(
        id = id,
        title = title,
        content = content,
        publishedAt = publishedAt,
        sourceId = sourceId,
        categoryId = categoryId,
        authorId = authorId,
        image = image
    )

fun News.toEntity() =
    NewsEntity(
        id = id,
        title = title,
        content = content,
        publishedAt = publishedAt,
        sourceId = sourceId,
        categoryId = categoryId,
        authorId = authorId,
        image = image
    )