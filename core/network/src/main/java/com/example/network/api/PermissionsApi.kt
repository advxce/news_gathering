package com.example.network.api

import com.example.network.dto.permission.PermissionDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface PermissionsApi {

    @GET("permissions")
    suspend fun getAllPermissions(): Response<List<PermissionDTO>>

    @GET("permissions/{id}")
    suspend fun getPermissionById(@Path("id") id:Long): Response<PermissionDTO>

    @POST("permissions")
    suspend fun createPermission(@Body permissionDTO: PermissionDTO): Response<PermissionDTO>

    @DELETE("permissions/{id}")
    suspend fun deletePermissionById(@Path("id") id: Long)


}