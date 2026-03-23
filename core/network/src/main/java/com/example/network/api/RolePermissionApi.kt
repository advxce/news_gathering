package com.example.network.api

import com.example.network.dto.rolePermission.RolePermissionDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface RolePermissionApi {

    @GET("role-permissions")
    suspend fun getAllRolePermissions(): Response<List<RolePermissionDTO>>

    @GET("role-permissions/{id}")
    suspend fun getRolePermissionById(@Path("id") id: Long): Response<RolePermissionDTO>

    @POST("role-permissions")
    suspend fun createRolePermission(@Body rolePermissionDTO: RolePermissionDTO): Response<RolePermissionDTO>

    @DELETE("role-permissions/{id}")
    suspend fun deleteRolePermissionById(@Path("id") id:Long)
}