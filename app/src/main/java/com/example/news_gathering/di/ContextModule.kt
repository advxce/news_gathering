package com.example.news_gathering.di

import android.app.Application
import android.content.Context
import com.example.network.di.ApplicationContext
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class ContextModule {

    @Provides
    @Singleton
    @ApplicationContext
    fun provideApplicationContext(application: Application): Context{
        return application.applicationContext
    }

}