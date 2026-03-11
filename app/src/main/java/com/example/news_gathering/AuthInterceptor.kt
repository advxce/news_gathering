package com.example.news_gathering


import okhttp3.Interceptor
import okhttp3.Response
import java.util.concurrent.atomic.AtomicReference

class AuthInterceptor(private val cachedToken: AtomicReference<String?>): Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()

        val token = cachedToken.get()

        if(token.isNullOrBlank()){
            return chain.proceed(original)
        }

        val request = original.newBuilder()
            .addHeader("Authorization","Bearer $token")
            .build()

        return chain.proceed(request)
    }

}