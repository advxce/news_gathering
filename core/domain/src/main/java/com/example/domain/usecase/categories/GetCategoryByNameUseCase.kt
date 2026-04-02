package com.example.domain.usecase.categories

import com.example.domain.model.Category
import com.example.domain.repository.CategoryRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GetCategoryByNameUseCase(
    private val categoryRepository: CategoryRepository
) {

    suspend operator fun invoke(categoryName: String): Category? = withContext(Dispatchers.IO) {
        return@withContext categoryRepository.getCategoryByName(categoryName)
    }

}