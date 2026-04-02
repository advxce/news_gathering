package com.example.news_gathering.di

import com.example.domain.repository.AuthRepository
import com.example.domain.repository.CategoryRepository
import com.example.domain.repository.NewsRepository
import com.example.domain.usecase.news.CreateNewsUseCase
import com.example.domain.usecase.news.FetchNewsByCategoryUseCase
import com.example.domain.usecase.categories.GetAllCategoryUseCase
import com.example.domain.usecase.news.GetAllNewsUseCase
import com.example.domain.usecase.categories.GetCategoryByIdUseCase
import com.example.domain.usecase.categories.GetCategoryByNameUseCase
import com.example.domain.usecase.news.GetNewsByCategoryUseCase
import com.example.domain.usecase.LoginUseCase
import com.example.domain.usecase.RegisterUseCase
import com.example.domain.usecase.news.SearchNewsUseCase
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class UseCaseModule {

    @Provides
    @Singleton
    fun provideLoginUseCase(
        authRepository: AuthRepository
    ) = LoginUseCase(authRepository)

    @Provides
    @Singleton
    fun provideRegisterUseCase(
        authRepository: AuthRepository
    ) = RegisterUseCase(authRepository)

    @Provides
    @Singleton
    fun provideGetAllNewsUseCase(
        newsRepository: NewsRepository
    ) = GetAllNewsUseCase(newsRepository)

    @Provides
    @Singleton
    fun provideGetNewsByCategoryUseCase(
        newsRepository: NewsRepository
    ) = GetNewsByCategoryUseCase(newsRepository)

    @Provides
    @Singleton
    fun provideSearchNewsUseCase(
        newsRepository: NewsRepository
    ) = SearchNewsUseCase(newsRepository)

    @Provides
    @Singleton
    fun provideGetCategoryByIdUseCase(
        categoryRepository: CategoryRepository
    ) = GetCategoryByIdUseCase(categoryRepository)

    @Provides
    @Singleton
    fun provideGetCategoryByNameUseCase(
        categoryRepository: CategoryRepository
    ) = GetCategoryByNameUseCase(categoryRepository)

    @Provides
    @Singleton
    fun provideCreateNewsUseCase(
        newsRepository: NewsRepository
    ) = CreateNewsUseCase(newsRepository)

    @Provides
    @Singleton
    fun provideGetAllCategoriesUseCase(
        categoryRepository: CategoryRepository
    ) = GetAllCategoryUseCase(categoryRepository)

    @Provides
    @Singleton
    fun provideFetchNewsByCategoryUseCase(
        newsRepository: NewsRepository
    ) = FetchNewsByCategoryUseCase(newsRepository)

}