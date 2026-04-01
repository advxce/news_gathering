package com.example.news_gathering

import android.app.Application
import androidx.lifecycle.ViewModelProvider
import com.example.data.di.DatabaseModule
import com.example.data.di.RepositoryModule
import com.example.network.api.AuthApi
import com.example.network.api.BackupApi
import com.example.network.api.CategoryApi
import com.example.network.api.CommentApi
import com.example.network.api.DatabaseApi
import com.example.network.api.LogsApi
import com.example.network.api.NewsApi
import com.example.network.api.NewsTagApi
import com.example.network.api.PermissionsApi
import com.example.network.api.RolePermissionApi
import com.example.network.api.RolesApi
import com.example.network.api.SourceApi
import com.example.network.api.SubscriptionsApi
import com.example.network.api.TagsApi
import com.example.network.api.UploadApi
import com.example.network.api.UserApi
import com.example.network.di.ApiModule
import com.example.network.di.NetworkModule
import com.example.network.di.TokenModule
import com.example.network.interceptor.AuthInterceptor
import com.example.network.utils.TokenStorage
import com.example.news.di.NewsMapperModule
import com.example.news.mapper.NewsMapper
import com.example.news_gathering.di.ContextModule
import com.example.news_gathering.di.UseCaseModule
import com.example.news_gathering.di.ViewModelModule
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

class NewsApp: Application() {

    lateinit var appComponent: AppComponent
        private set

    override fun onCreate() {
        super.onCreate()

        appComponent = DaggerAppComponent.builder()
            .application(this)
            .build()
    }
}

@Singleton
@Component(
    modules = [
        ApiModule::class,
        NetworkModule::class,
        TokenModule::class,
        ContextModule::class,
        DatabaseModule::class,
        RepositoryModule::class,
        UseCaseModule::class,
        ViewModelModule::class,
        NewsMapperModule::class
    ]
)
interface AppComponent{

    fun viewModelFactory(): ViewModelProvider.Factory

    fun inject(mainActivity: MainActivity): MainActivity

    @Component.Builder
    interface Builder{
        @BindsInstance
        fun application(application: Application): Builder
        fun build(): AppComponent

    }

}



