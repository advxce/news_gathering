package com.example.network.api

import com.example.network.dto.role.RoleDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface RolesAPi {

    @GET("roles")
    suspend fun getAllRoles(): Response<List<RoleDTO>>

    @POST("roles")
    suspend fun createRole(@Body roleDto:RoleDTO): Response<RoleDTO>

}