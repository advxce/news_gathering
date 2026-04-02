package com.example.news.states

import com.example.news.model.NewsUi

interface NewsEffect {
    data class NavigateToNewsDetail(val news: NewsUi): NewsEffect
    data class ShowError(val msg:String): NewsEffect
    object NavigateToCreate
}


