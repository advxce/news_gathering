package com.example.network.api

import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.POST

interface BackupApi {

    @POST("backups/create")
    suspend fun createBackup(): Response<ResponseBody>

}