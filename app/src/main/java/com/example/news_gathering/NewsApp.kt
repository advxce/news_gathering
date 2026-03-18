package com.example.news_gathering

import android.app.Application
import android.content.Context
import com.example.data.di.DatabaseModule
import com.example.data.di.RepositoryModule
import com.example.data.repository.UserRepository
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
import com.example.network.di.ApplicationContext
import com.example.network.di.NetworkModule
import com.example.network.di.TokenModule
import com.example.network.interceptor.AuthInterceptor
import com.example.network.utils.TokenStorage
import com.example.news_gathering.di.ContextModule
import dagger.BindsInstance
import dagger.Component
import javax.inject.Qualifier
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
        RepositoryModule::class
    ]
)
interface AppComponent{

    //network
    fun authApi(): AuthApi
    fun newsApi(): NewsApi
    fun userApi(): UserApi
    fun commentApi(): CommentApi
    fun backupApi(): BackupApi
    fun categoryApi(): CategoryApi
    fun databaseApi(): DatabaseApi
    fun logsApi(): LogsApi
    fun newsTagApi(): NewsTagApi
    fun permissionsApi(): PermissionsApi
    fun rolePermissionsApi(): RolePermissionApi
    fun rolesApi(): RolesApi
    fun sourceApi(): SourceApi
    fun subscriptionsApi(): SubscriptionsApi
    fun tagsApi(): TagsApi
    fun uploadApi(): UploadApi
    //utils
    fun tokenStorage(): TokenStorage
    fun authInterceptor(): AuthInterceptor


    fun inject(mainActivity: MainActivity): MainActivity

    @Component.Builder
    interface Builder{
        @BindsInstance
        fun application(application: Application): Builder
        fun build(): AppComponent

    }

}



