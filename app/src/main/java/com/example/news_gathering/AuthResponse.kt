package com.example.news_gathering

import kotlinx.serialization.Serializable

@Serializable
data class AuthResponse(
    val token:String,
)
