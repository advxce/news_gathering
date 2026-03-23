package com.example.news_gathering

import kotlinx.serialization.Serializable

@Serializable
data class LoginBody(
    val username:String,
    val password: String,
)
