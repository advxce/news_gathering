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
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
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


    fun onAction(action: NewsAction){
        when(action){
            NewsAction.GetAllNews -> {}
            is NewsAction.Search -> {}
            is NewsAction.SelectCategory -> {}
            NewsAction.ClearSearch -> {}
        }
    }

//    fun getNewsPagingData(){
//        viewModelScope.launch {
            @OptIn(ExperimentalCoroutinesApi::class)
            val newsPagingData: Flow<PagingData<NewsUi>> = combine(
                _searchQuery,
                _currentCategory
            ) { query, category ->
                when {
                    query.isNotBlank() -> searchNewsUseCase(query).map{it.map{newsMapper.toUi(it)}}
                    category != null -> getNewsByCategoryUseCase(category).map{it.map{newsMapper.toUi(it)}}
                    else -> getAllNewsUseCase().map{it.map{newsMapper.toUi(it)}}
                }
            }.flatMapLatest { it }
                .cachedIn(viewModelScope)

//            newsPagingData.collect { pagingData->
//                _state.value = NewsState.Success(pagingData)
//            }
//
//        }
//    }


    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setCategory(category: String?) {
        _currentCategory.value = category
    }

    fun clearSearch() {
        _searchQuery.value = ""
    }




}