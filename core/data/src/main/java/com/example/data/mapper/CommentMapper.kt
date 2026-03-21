package com.example.data.mapper

import com.example.data.entity.CommentsEntity
import com.example.domain.model.Comment
import com.example.network.dto.comment.CommentDTO

fun CommentDTO.toEntity() =
    CommentsEntity(
        id = id,
        newsId = newsId,
        userId = userId,
        text = text,
        createdAt = createdAt
    )

fun CommentsEntity.toDTO() =
    CommentDTO(
        id = id,
        newsId = newsId,
        userId = userId,
        text = text,
        createdAt = createdAt
    )

fun Comment.toEntity() =
    CommentsEntity(
        id = id,
        newsId = newsId,
        userId = userId,
        text = text,
        createdAt =createdAt
    )

fun CommentsEntity.toDomain() =
    Comment(
        id = id,
        newsId = newsId,
        userId = userId,
        text = text,
        createdAt = createdAt
    )