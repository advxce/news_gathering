package com.example.data.repository

import android.util.Log
import com.example.data.dao.CommentDao
import com.example.data.entity.CommentsEntity
import com.example.data.mapper.toEntity
import com.example.network.api.CommentApi
import com.example.network.dto.comment.CommentBody
import com.example.network.utils.NetworkChecker
import okio.IOException
import javax.inject.Inject

class CommentRepository @Inject constructor(
    private val commentDao: CommentDao,
    private val commentApi: CommentApi,
    private val networkChecker: NetworkChecker
) {

    suspend fun getCommentsByUser(userId: Long): List<CommentsEntity> {
        if (networkChecker.hasInternetConnection()) {
            try {
                val response = commentApi.getCommentByUserId(userId)
                if (response.isSuccessful) {
                    response.body()?.let { remoteComments ->
                        val comments = remoteComments.map { it.toEntity() }
                        commentDao.insertAllComments(comments)
                        return comments
                    }
                }
            } catch (e: Exception) {
                Log.e("CommentRepo", "Error fetching comments from server", e)
            }
        }

        return commentDao.getCommentsByUser(userId)
    }


    suspend fun getCommentsByNews(newsId: Long): List<CommentsEntity> {
        return commentDao.getCommentsByNews(newsId)
    }


    suspend fun createComment(
        userId: Long,
        newsId: Long,
        content: String
    ): CommentsEntity {
        if (!networkChecker.hasInternetConnection()) {
            throw IOException("No internet connection")
        }

        val commentBody = CommentBody(
            userId = userId,
            newsId = newsId,
            text = content
        )
        val response = commentApi.createComment(commentBody)

        if (!response.isSuccessful) {
            throw IOException("Failed to create comment: ${response.code()}")
        }

        val createdComment = response.body()
            ?: throw IllegalStateException("Server returned empty body")

        val commentEntity = createdComment.toEntity()
        commentDao.createComment(commentEntity)

        return commentEntity
    }

}