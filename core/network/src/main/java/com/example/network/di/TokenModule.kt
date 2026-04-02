package com.example.network.di

import android.content.Context
import com.example.network.interceptor.AuthInterceptor
import com.example.network.utils.TokenStorage
import dagger.Module
import dagger.Provides
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.util.concurrent.atomic.AtomicReference
import javax.inject.Qualifier
import javax.inject.Singleton

@Module
class TokenModule {

    @Provides
    @Singleton
    fun provideTokenStorage(@ApplicationContext context: Context): TokenStorage {
        return TokenStorage(context)
    }


    @Provides
    @Singleton
    fun provideAuthInterceptor(
        tokenStorage: TokenStorage
    ): AuthInterceptor {
        return AuthInterceptor(tokenStorage)
    }

}


@Qualifier
@Retention(AnnotationRetention.RUNTIME)
annotation class ApplicationContext