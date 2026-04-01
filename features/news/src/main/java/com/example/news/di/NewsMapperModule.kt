package com.example.news.di

import com.example.domain.usecase.categories.GetCategoryByIdUseCase
import com.example.domain.usecase.categories.GetCategoryByNameUseCase
import com.example.news.mapper.NewsMapper
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class NewsMapperModule {

    @Provides
    @Singleton
    fun provideNewsMapper(
        getCategoryByIdUseCase: GetCategoryByIdUseCase,
        getCategoryByNameUseCase: GetCategoryByNameUseCase
    ): NewsMapper =
        NewsMapper(getCategoryByIdUseCase,getCategoryByNameUseCase)

}