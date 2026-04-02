package com.example.news.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.usecase.news.CreateNewsUseCase
import com.example.domain.usecase.categories.GetAllCategoryUseCase
import com.example.domain.usecase.categories.GetCategoryByNameUseCase
import com.example.news.mapper.NewsMapper
import com.example.news.mapper.toUi
import com.example.news.model.CategoryUi
import com.example.news.model.NewsUi
import jakarta.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.collections.map
import kotlin.collections.orEmpty

class CreateNewsViewModel @Inject constructor(
    private val getAllCategoryUseCase: GetAllCategoryUseCase,
    private val createNewsUseCase: CreateNewsUseCase,
    private val getCategoryByNameUseCase: GetCategoryByNameUseCase,
    private val newsMapper: NewsMapper
): ViewModel() {

    val categories: StateFlow<List<CategoryUi>> = getAllCategoryUseCase.invoke()
        .map{ it.getOrNull().orEmpty().map { it.toUi() }}
        .stateIn(
            viewModelScope,
            started = SharingStarted.Eagerly,
            emptyList())


    fun createNews(title:String, content:String, categoryName:String, authorId: Long, image: String){
        viewModelScope.launch {
            val newsUi = NewsUi(
                id = System.currentTimeMillis(),
                title = title,
                content = content,
                categoryName = categoryName,
                authorId = authorId,
                image = image,
                publishedAt = System.currentTimeMillis().toString(),
                sourceId = -1
            )

            createNewsUseCase(newsMapper.toDomain(newsUi))
        }

    }

}