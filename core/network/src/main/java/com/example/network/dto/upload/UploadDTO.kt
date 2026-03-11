package com.example.network.dto.upload

import kotlinx.serialization.Serializable

@Serializable
data class UploadDTO(
    val id:Long? = null,
    val newsId:Long? = null,
    val filePath:String,
    val fileType:String? = null,
)
