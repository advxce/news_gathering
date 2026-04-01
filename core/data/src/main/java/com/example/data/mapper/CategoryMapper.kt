package com.example.data.mapper

import com.example.data.entity.CategoryEntity
import com.example.domain.model.Category
import com.example.network.dto.category.CategoryDTO

fun CategoryEntity.toDomain() = Category(
    id,
    name,
    description
)

fun Category.toEntity() = CategoryEntity(
    id,
    name,
    description
)

fun CategoryDTO.toEntity() =
    CategoryEntity(
        id ?: -1,
        name,
        description
    )