package com.example.data.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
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


    @Query("SELECT * FROM news ORDER BY publishedAt DESC")
    fun getNewsPagingSource(): PagingSource<Int, NewsEntity>

    @Query("SELECT id FROM news")
    suspend fun getAllIds(): List<Long>

    @Update
    suspend fun updateNews(news: NewsEntity)

    @Query("DELETE FROM news WHERE id IN (:ids)")
    suspend fun deleteNewsByIds(ids: List<Long>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun createNews(newsEntity: NewsEntity)

    @Query("""
    SELECT EXISTS(
        SELECT 1 FROM news n 
        WHERE n.categoryId = (SELECT id FROM categories WHERE name = :categoryName)
    )
""")
    suspend fun hasNewsByCategoryName(categoryName: String): Boolean

    @Query("""
        SELECT n.* FROM news n
        INNER JOIN categories c ON n.categoryId = c.id
        WHERE c.name = :categoryName
        ORDER BY n.publishedAt DESC
    """)
    fun getPagingSourceByCategoryName(categoryName: String): PagingSource<Int, NewsEntity>


    @Query("SELECT * FROM news WHERE title LIKE '%' || :title || '%' ORDER BY publishedAt DESC")
    fun searchNewsByTitle(title: String): PagingSource<Int,NewsEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNews(news: List<NewsEntity>)

    @Query("DELETE FROM news")
    suspend fun clearAll()
}