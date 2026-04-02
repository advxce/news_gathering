package com.example.news.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import com.example.domain.model.News
import com.example.domain.usecase.news.GetAllNewsUseCase
import com.example.domain.usecase.news.GetNewsByCategoryUseCase
import com.example.domain.usecase.news.SearchNewsUseCase
import com.example.news.mapper.NewsMapper
import com.example.news.mapper.toUi
import com.example.news.model.NewsUi
import com.example.news.states.NewsAction
import com.example.news.states.NewsEffect
import com.example.news.states.NewsState
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

class NewsViewModel @Inject constructor(
    private val getAllNewsUseCase: GetAllNewsUseCase,
    private val getNewsByCategoryUseCase: GetNewsByCategoryUseCase,
    private val searchNewsUseCase: SearchNewsUseCase,
    private val newsMapper: NewsMapper
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _currentCategory = MutableStateFlow<String?>(null)
    val currentCategory: StateFlow<String?> = _currentCategory.asStateFlow()

    private val _state = MutableStateFlow<NewsState>(NewsState.Idle)
    val state: StateFlow<NewsState>
        get() = _state.asStateFlow()

    private val _effect = MutableSharedFlow<NewsEffect>()
    val effect: SharedFlow<NewsEffect>
        get() = _effect.asSharedFlow()


    @OptIn(ExperimentalCoroutinesApi::class)
    val newsPagingData: Flow<PagingData<NewsUi>> = combine(
        _searchQuery,
        _currentCategory
    ) { query, category ->
        when {
            query.isNotBlank() -> searchNewsUseCase(query)
                .map { it.map { newsMapper.toUi(it) } }

            category != null -> getNewsByCategoryUseCase(category)
                .map { it.map { newsMapper.toUi(it) } }

            else -> getAllNewsUseCase()
                .map { it.map { newsMapper.toUi(it) } }
        }
    }.flatMapLatest { it }
        .cachedIn(viewModelScope)
        .catch { e ->
            viewModelScope.launch {
                _effect.emit(NewsEffect.ShowError(e.message ?: "Unknown error"))
            }
            emit(PagingData.empty())
        }


    init {
        loadNews()
    }

    fun onAction(action: NewsAction) {
        when (action) {
            NewsAction.GetAllNews -> {
                _searchQuery.value = ""
                _currentCategory.value = null
            }

            is NewsAction.Search -> {
                searchNews(action.query)
            }

            is NewsAction.SelectCategory -> {
                selectCategory(action.categoryName)
            }

            NewsAction.ClearSearch -> {
                clearSearch()
            }
        }
    }

    private fun searchNews(query: String) {
        viewModelScope.launch {
            _searchQuery.value = query
        }
    }

    private fun selectCategory(categoryName: String?) {
        viewModelScope.launch {
            _currentCategory.value = categoryName
        }
    }


    private fun loadNews() {
        _state.value = NewsState.Loading
        viewModelScope.launch {
            newsPagingData.collect { pagingData->
                _state.value  = NewsState.Success(pagingData)
            }
        }
    }



    fun clearSearch() {
        _searchQuery.value = ""
    }

    fun navigateToDetails(newsUi: NewsUi) {
        viewModelScope.launch {
            _effect.emit(NewsEffect.NavigateToNewsDetail(newsUi))
        }
    }

}