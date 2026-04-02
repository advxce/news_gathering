package com.example.domain.usecase.categories

import android.util.Log
import com.example.domain.model.Category
import com.example.domain.repository.CategoryRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map

class GetAllCategoryUseCase(
    private val categoryRepository: CategoryRepository
) {

    operator fun invoke(): Flow<Result<List<Category>>> {
        return categoryRepository.getAllCategories()
            .map { categories ->
                if (categories.isEmpty()) {
                    Log.d("Category", "no category usecase")
                    Result.failure(IllegalStateException("No categories found"))
                } else {
                    Log.d("Category", "${categories} usecase")
                    Result.success(categories)
                }
            }
            .flowOn(Dispatchers.IO)
            .catch { e ->
                emit(Result.failure(IllegalStateException("Failed to load categories: ${e.message}")))
            }
    }
}