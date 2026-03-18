package com.example.network.api

import com.example.network.dto.user.UserDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface UserApi {

    @GET("users")
    suspend fun getAllUsers(): Response<List<UserDTO>>

    @GET("users/{id}")
    suspend fun getUserById(@Path("id") id: Long): Response<UserDTO>

    @POST("users")
    suspend fun createUser(@Body userDTO:UserDTO): Response<UserDTO>

    @DELETE("users/{id}")
    suspend fun deleteUserById(@Path("id") id: Long)

    @POST("users/{id}")
    suspend fun updateUser(@Path("id") id: Long, @Body userDTO: UserDTO): Response<UserDTO>

}