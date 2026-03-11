package com.example.news_gathering

import android.app.Application

class NewsApp: Application() {
    override fun onCreate() {
        super.onCreate()
        ApiClient.init(this)
    }
}