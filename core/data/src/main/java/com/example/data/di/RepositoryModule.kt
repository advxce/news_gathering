package com.example.data.di

import com.example.data.dao.CategoryDao
import com.example.data.dao.NewsDao
import com.example.data.dao.UserDao
import com.example.data.repository.AuthRepositoryImpl
import com.example.data.repository.CategoryRepositoryImpl
import com.example.data.repository.NewsRepositoryImpl
import com.example.data.repository.UserRepositoryImpl
import com.example.domain.repository.AuthRepository
import com.example.domain.repository.CategoryRepository
import com.example.domain.repository.NewsRepository
import com.example.domain.repository.UserRepository
import com.example.network.api.AuthApi
import com.example.network.api.CategoryApi
import com.example.network.api.NewsApi
import com.example.network.api.UserApi
import com.example.network.utils.NetworkChecker
import com.example.network.utils.TokenStorage
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class RepositoryModule {

    @Provides
    @Singleton
    fun provideUserRepository(
        dao: UserDao,
        api: UserApi,
        networkChecker: NetworkChecker
    ): UserRepository =
        UserRepositoryImpl(dao, api, networkChecker)

    @Provides
    @Singleton
    fun provideAuthRepository(
        authApi: AuthApi,
        userDao: UserDao,
        tokenStorage: TokenStorage,
        networkChecker: NetworkChecker
    ): AuthRepository = AuthRepositoryImpl(authApi, userDao, tokenStorage, networkChecker)

    @Provides
    @Singleton
    fun provideNewsRepository(
        dao: NewsDao,
        api: NewsApi,
        networkChecker: NetworkChecker
    ): NewsRepository = NewsRepositoryImpl(
        dao, api, networkChecker
    )

    @Provides
    @Singleton
    fun provideCategoryRepository(
        dao: CategoryDao,
        api: CategoryApi,
        networkChecker: NetworkChecker
    ): CategoryRepository = CategoryRepositoryImpl(
        dao,
        api,
        networkChecker
    )
}