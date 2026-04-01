package com.example.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.dao.CategoryDao
import com.example.data.dao.CommentDao
import com.example.data.dao.LogsDao
import com.example.data.dao.NewsDao
import com.example.data.dao.PermissionDao
import com.example.data.dao.RoleDao
import com.example.data.dao.UserDao
import com.example.data.entity.CategoryEntity
import com.example.data.entity.CommentsEntity
import com.example.data.entity.LogsEntity
import com.example.data.entity.NewsEntity
import com.example.data.entity.NewsTagEntity
import com.example.data.entity.PermissionEntity
import com.example.data.entity.RoleEntity
import com.example.data.entity.RolePermissionsEntity
import com.example.data.entity.SourceEntity
import com.example.data.entity.SubscriptionEntity
import com.example.data.entity.TagsEntity
import com.example.data.entity.UploadEntity
import com.example.data.entity.UserEntity

@Database(
    entities = [
        CategoryEntity::class,
        CommentsEntity::class,
        LogsEntity::class,
        NewsEntity::class,
        NewsTagEntity::class,
        PermissionEntity::class,
        RoleEntity::class,
        RolePermissionsEntity::class,
        SourceEntity::class,
        SubscriptionEntity::class,
        TagsEntity::class,
        UploadEntity::class,
        UserEntity::class
    ],
    version = 2,
    exportSchema = true
)
abstract class NewsDatabase() : RoomDatabase() {
    abstract fun commentDao(): CommentDao
    abstract fun logsDao(): LogsDao
    abstract fun permissionDao(): PermissionDao
    abstract fun roleDao(): RoleDao
    abstract fun userDao(): UserDao
    abstract fun newsDao(): NewsDao
    abstract fun categoryDao(): CategoryDao

    companion object{
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("ALTER TABLE user ADD COLUMN token TEXT")
                database.execSQL("ALTER TABLE user ADD COLUMN isAuthenticated INTEGER NOT NULL DEFAULT 0")
                database.execSQL("ALTER TABLE user ADD COLUMN lastLoginTime INTEGER NOT NULL DEFAULT 0")
            }
        }
    }
}