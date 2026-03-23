package com.example.news_gathering

import kotlinx.serialization.Serializable

@Serializable
data class RegisterBody(
    val username:String,
    val password: String,
    val email:String
)
