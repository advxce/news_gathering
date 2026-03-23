package com.example.network.api

import com.example.network.dto.database.AddNewsBody
import com.example.network.dto.database.CleanupLogsBody
import com.example.network.dto.database.RegisterBackupBody
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface DatabaseApi {

    @POST("db/add-news")
    suspend fun addNews(@Body addNewsBody: AddNewsBody)

    @POST("db/cleanup-logs")
    suspend fun cleanupLogs(@Body cleanupLogsBody: CleanupLogsBody )

    @POST("db/register-backup")
    suspend fun registerBackup(@Body registerBackupBody: RegisterBackupBody)

    @GET("db/report/news-by-category")
    suspend fun reportNewsByCategory(): Response<List<Map<String, Any>>>

    @GET("db/fn/news-count")
    suspend fun fnNewsCount(@Query("source_id") sourceId: Int): Response<Int>

    @GET("db/fn/avg-comments")
    suspend fun fnAvgComments(): Response<Double>

    @GET("db/fn/active-sources")
    suspend fun fnActiveSources(): Response<Int>
}