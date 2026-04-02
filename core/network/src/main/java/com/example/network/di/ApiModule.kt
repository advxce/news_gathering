package com.example.network.di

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
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
class ApiModule {

    @Provides
    @Singleton
    fun provideAuthApi(retrofit: Retrofit): AuthApi{
        return retrofit.create(AuthApi::class.java)
    }

    @Provides
    @Singleton
    fun provideBackupApi(retrofit: Retrofit): BackupApi{
        return retrofit.create(BackupApi::class.java)
    }

    @Provides
    @Singleton
    fun provideCategoryApi(retrofit: Retrofit): CategoryApi{
        return retrofit.create(CategoryApi::class.java)
    }

    @Provides
    @Singleton
    fun provideCommentApi(retrofit: Retrofit): CommentApi{
        return retrofit.create(CommentApi::class.java)
    }

    @Provides
    @Singleton
    fun provideDatabaseApi(retrofit: Retrofit): DatabaseApi{
        return retrofit.create(DatabaseApi::class.java)
    }

    @Provides
    @Singleton
    fun provideLogsApi(retrofit: Retrofit): LogsApi{
        return retrofit.create(LogsApi::class.java)
    }

    @Provides
    @Singleton
    fun provideNewsApi(retrofit: Retrofit): NewsApi{
        return retrofit.create(NewsApi::class.java)
    }

    @Provides
    @Singleton
    fun provideNewsTagApi(retrofit: Retrofit): NewsTagApi{
        return retrofit.create(NewsTagApi::class.java)
    }

    @Provides
    @Singleton
    fun providePermissionsApi(retrofit: Retrofit): PermissionsApi{
        return retrofit.create(PermissionsApi::class.java)
    }

    @Provides
    @Singleton
    fun provideRolePermissionsApi(retrofit: Retrofit): RolePermissionApi{
        return retrofit.create(RolePermissionApi::class.java)
    }

    @Provides
    @Singleton
    fun provideRolesApi(retrofit: Retrofit): RolesApi{
        return retrofit.create(RolesApi::class.java)
    }

    @Provides
    @Singleton
    fun provideSourceApi(retrofit: Retrofit): SourceApi{
        return retrofit.create(SourceApi::class.java)
    }

    @Provides
    @Singleton
    fun provideSubscriptionsApi(retrofit: Retrofit): SubscriptionsApi{
        return retrofit.create(SubscriptionsApi::class.java)
    }

    @Provides
    @Singleton
    fun provideTagsApi(retrofit: Retrofit): TagsApi{
        return retrofit.create(TagsApi::class.java)
    }

    @Provides
    @Singleton
    fun provideUploadApi(retrofit: Retrofit): UploadApi{
        return retrofit.create(UploadApi::class.java)
    }

    @Provides
    @Singleton
    fun provideUserApi(retrofit: Retrofit): UserApi{
        return retrofit.create(UserApi::class.java)
    }

}