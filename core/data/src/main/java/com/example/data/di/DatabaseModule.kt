package com.example.data.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.dao.CommentDao
import com.example.data.dao.LogsDao
import com.example.data.dao.PermissionDao
import com.example.data.dao.RoleDao
import com.example.data.dao.UserDao
import com.example.data.database.NewsDatabase
import com.example.network.di.ApplicationContext
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): NewsDatabase{
        return Room.databaseBuilder(
            context,
            NewsDatabase::class.java,
            DATABASE_NAME
        )
            .addMigrations(NewsDatabase.MIGRATION_1_2)
            .build()
    }

    @Provides
    @Singleton
    fun provideCommentDao(db: NewsDatabase): CommentDao = db.commentDao()

    @Provides
    @Singleton
    fun provideLogsDao(db: NewsDatabase): LogsDao = db.logsDao()

    @Provides
    @Singleton
    fun providePermissionDao(db: NewsDatabase): PermissionDao = db.permissionDao()

    @Provides
    @Singleton
    fun provideRoleDao(db: NewsDatabase): RoleDao = db.roleDao()

    @Provides
    @Singleton
    fun provideUserDao(db: NewsDatabase): UserDao = db.userDao()


    companion object{
        private const val DATABASE_NAME = "news_gathering"
    }

}