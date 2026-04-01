package com.example.domain.usecase.categories

import com.example.domain.model.Category
import com.example.domain.repository.CategoryRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GetCategoryByIdUseCase(
    private val categoryRepository: CategoryRepository
) {

    suspend operator fun invoke(categoryId: Long): Category = withContext(Dispatchers.IO) {
        val category = categoryRepository.getCategoryById(categoryId)
        return@withContext category
    }

}