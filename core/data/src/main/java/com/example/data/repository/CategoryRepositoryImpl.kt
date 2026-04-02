package com.example.data.repository

import android.util.Log
import com.example.data.dao.CategoryDao
import com.example.data.mapper.toDomain
import com.example.data.mapper.toEntity
import com.example.domain.model.Category
import com.example.domain.repository.CategoryRepository
import com.example.network.api.CategoryApi
import com.example.network.utils.NetworkChecker
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val categoryDao: CategoryDao,
    private val categoryApi: CategoryApi,
    private val networkChecker: NetworkChecker
) : CategoryRepository {
    override fun getAllCategories(): Flow<List<Category>> {
        val networkFlow = flow {
            if (networkChecker.hasInternetConnection()) {
                try {
                    val response = categoryApi.getAllCategories()
                    if (response.isSuccessful) {
                        val categoryDto = response.body()
                        if (!categoryDto.isNullOrEmpty()) {
                            categoryDao.insertAllCategories(categoryDto.map { it.toEntity() })
                        }
                    }
                } catch (e: Exception) {
                    Log.e("Category", "Network error: ${e.message}")
                }
            }
            emit(Unit)
        }

        val dbFlow = categoryDao.getAllCategory().map { list ->
            list.map { it.toDomain() }
        }

        return networkFlow.flatMapConcat {
            dbFlow
        }.flowOn(Dispatchers.IO)
    }

    override suspend fun getCategoryById(categoryId: Long): Category? {
        return try {
            val categoryEntity = categoryDao.getCategoryById(categoryId)
            categoryEntity?.toDomain()
        } catch (e: Exception) {
            Log.e("Category", "Error getting category by id: $categoryId", e)
            null
        }
    }

    override suspend fun getCategoryByName(categoryName: String): Category? {
        return try {
            val categoryEntity = categoryDao.getCategoryByName(categoryName)
            categoryEntity?.toDomain()
        } catch (e: Exception) {
            Log.e("Category", "Error getting category by name: $categoryName", e)
            null
        }
    }


}