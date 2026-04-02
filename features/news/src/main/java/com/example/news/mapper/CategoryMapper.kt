package com.example.news.mapper

import com.example.domain.model.Category
import com.example.news.model.CategoryUi

fun Category.toUi() =
    CategoryUi(
        id,
        name
    )