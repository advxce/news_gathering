package com.example.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.entity.NewsEntity
import com.example.data.entity.UserEntity
import com.example.network.dto.news.NewsDTO
import kotlinx.coroutines.flow.Flow
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

@Dao
interface NewsDao {

    @Query("SELECT * FROM news")
    fun getAllNews():Flow<List<NewsEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun createNews(newsEntity: NewsEntity)

    @Query("""
        SELECT n.* FROM news n
        INNER JOIN categories c ON n.categoryId = c.id
        WHERE c.name = :categoryName
    """)
    fun getNewsByCategoryName(categoryName: String): Flow<List<NewsEntity>>


    @Query("SELECT * FROM news WHERE title LIKE :title || '%'")
    fun searchNewsByTitle(title: String): Flow<List<NewsEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNews(news: List<NewsEntity>)
}