package com.example.data.dao

import androidx.room.Dao
import androidx.room.Query
import com.example.data.entity.LogsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LogsDao {

    @Query("""
        SELECT l.* FROM logs l
        WHERE l.userId = :userId
        ORDER BY l.id DESC
    """)
    fun getUserLogs(userId: Long): Flow<List<LogsEntity>>

}