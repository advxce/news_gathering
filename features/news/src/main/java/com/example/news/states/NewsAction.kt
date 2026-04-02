package com.example.news.states

interface NewsAction {
    object GetAllNews: NewsAction
    data class Search(val query: String): NewsAction
    data class SelectCategory(val categoryName:String?): NewsAction
    object ClearSearch: NewsAction
}