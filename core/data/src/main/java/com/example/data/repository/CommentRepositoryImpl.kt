package com.example.data.repository

import android.util.Log
import com.example.data.dao.CommentDao
import com.example.data.entity.CommentsEntity
import com.example.data.mapper.toDomain
import com.example.data.mapper.toEntity
import com.example.domain.model.Comment
import com.example.domain.repository.CommentRepository
import com.example.network.api.CommentApi
import com.example.network.dto.comment.CommentBody
import com.example.network.utils.NetworkChecker
import okio.IOException
import javax.inject.Inject

class CommentRepositoryImpl @Inject constructor(
    private val commentDao: CommentDao,
    private val commentApi: CommentApi,
    private val networkChecker: NetworkChecker
): CommentRepository {

    override suspend fun getCommentsByUser(userId: Long): List<Comment> {
        if (networkChecker.hasInternetConnection()) {
            try {
                val response = commentApi.getCommentByUserId(userId)
                if (response.isSuccessful) {
                    response.body()?.let { remoteComments ->
                        val comments = remoteComments.map { it.toEntity() }
                        commentDao.insertAllComments(comments)
                        val result = comments.map { it.toDomain() }
                        return result
                    }
                }
            } catch (e: Exception) {
                Log.e("CommentRepo", "Error fetching comments from server", e)
            }
        }

        return commentDao.getCommentsByUser(userId).map { it.toDomain() }
    }


    override suspend fun getCommentsByNews(newsId: Long): List<Comment> {
        return commentDao.getCommentsByNews(newsId).map { it.toDomain() }
    }


    override suspend fun createComment(
        userId: Long,
        newsId: Long,
        content: String
    ): Comment {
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

        return commentEntity.toDomain()
    }

}