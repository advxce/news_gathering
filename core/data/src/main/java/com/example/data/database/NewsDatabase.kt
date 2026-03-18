package com.example.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.data.dao.CommentDao
import com.example.data.dao.LogsDao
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
    version = 1,
    exportSchema = true
)
abstract class NewsDatabase() : RoomDatabase() {
    abstract fun commentDao(): CommentDao
    abstract fun logsDao(): LogsDao
    abstract fun permissionDao(): PermissionDao
    abstract fun roleDao(): RoleDao
    abstract fun userDao(): UserDao
}