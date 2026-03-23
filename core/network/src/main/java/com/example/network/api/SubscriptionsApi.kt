package com.example.network.api

import com.example.network.dto.subscription.SubscriptionDTO
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface SubscriptionsApi {

    @GET("subscriptions")
    suspend fun getAllSubscriptions(): Response<List<SubscriptionDTO>>

    @GET("subscriptions/{id}")
    suspend fun getSubscriptionById(@Path("id") id: Long): Response<SubscriptionDTO>

    @GET("subscriptions/user/{userId}")
    suspend fun getSubscriptionsByUserId(@Path("userId") userId:Long): Response<List<SubscriptionDTO>>

    @POST("subscriptions")
    suspend fun createSubscription(@Body subscriptionDTO:SubscriptionDTO): Response<SubscriptionDTO>

    @DELETE("subscriptions/{id}")
    suspend fun deleteSubscriptionById(@Path("id") id:Long)

}