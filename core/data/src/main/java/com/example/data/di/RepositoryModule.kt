package com.example.data.di

import com.example.data.dao.UserDao
import com.example.data.repository.UserRepository
import com.example.network.api.UserApi
import com.example.network.utils.NetworkChecker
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
    ) =
        UserRepository(dao, api, networkChecker)

}