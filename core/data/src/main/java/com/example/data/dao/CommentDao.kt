package com.example.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.entity.CommentsEntity

@Dao
interface CommentDao {

   @Insert(onConflict = OnConflictStrategy.REPLACE)
   suspend fun createComment(commentsEntity: CommentsEntity)

   @Delete
   suspend fun deleteComment(commentsEntity: CommentsEntity)

   @Query("SELECT * FROM comments WHERE userId = :userId")
   suspend fun getCommentsByUser(userId: Long): List<CommentsEntity>

   @Query("SELECT * FROM comments WHERE newsId = :newsId")
   suspend fun getCommentsByNews(newsId: Long): List<CommentsEntity>

   @Insert(onConflict = OnConflictStrategy.REPLACE)
   suspend fun insertAllComments(comments: List<CommentsEntity>)

}
