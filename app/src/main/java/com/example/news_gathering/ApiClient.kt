//package com.example.news_gathering
//
//import android.annotation.SuppressLint
//import android.content.Context
//import android.util.Log
//import com.example.network.api.AuthApi
//import com.example.network.api.CommentApi
//import com.example.network.api.DatabaseApi
//import com.example.network.api.LogsApi
//import com.example.network.interceptor.AuthInterceptor
//import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
//import kotlinx.coroutines.CoroutineScope
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.cancel
//import kotlinx.coroutines.delay
//import kotlinx.coroutines.launch
//import kotlinx.serialization.json.Json
//import okhttp3.MediaType.Companion.toMediaType
//import okhttp3.OkHttpClient
//import retrofit2.Retrofit
//import java.util.concurrent.atomic.AtomicReference
//
//object ApiClient {
//
//    private const val BASE_URL = "http://10.0.2.2:8100/api/"
//
//    private var tokenStorage: TokenStorage2? = null
//
//    private val cachedToken = AtomicReference<String?>(null)
//
//    private var authInterceptor: AuthInterceptor? = null
//
//    // ✅ ОДИН экземпляр HTTP клиента
//    private var okHttpClient: OkHttpClient? = null
//
//    // ✅ ОДИН экземпляр Retrofit
//    private var retrofit: Retrofit? = null
//
//    fun init(context: Context){
//        if(tokenStorage == null){
//            synchronized(this){
//                if(tokenStorage == null){
//                    tokenStorage = TokenStorage2(context.applicationContext)
//                    startTokenCacheUpdater()
//                    authInterceptor = AuthInterceptor(tokenStorage!!)
//                    okHttpClient = createOkHttpClient()
//                    retrofit = createRetrofit()
//                }
//            }
//        }
//    }
//
//    suspend fun saveToken(token: String) {
//        checkInitialized()
//        Log.i("ApiClient", "💾 Сохраняем токен: ${token.take(20)}...")
//        tokenStorage?.saveToken(token)
//        cachedToken.set(token)  // Мгновенно обновляем кэш
//        Log.i("ApiClient", "✅ Токен сохранен и закэширован")
//    }
//
//    private fun startTokenCacheUpdater() {
//        CoroutineScope(Dispatchers.IO).launch {
//            while (true) {
//                try {
//                    // Обновляем кэш каждые 5 минут
//                    val freshToken = tokenStorage?.getToken()
//                    cachedToken.set(freshToken)
//                    kotlinx.coroutines.delay(5 * 60 * 1000)
//                } catch (e: Exception) {
//                    kotlinx.coroutines.delay(60_000)
//                }
//            }
//        }
//    }
//
//    private fun createOkHttpClient(): OkHttpClient {
//        return OkHttpClient.Builder()
//            .addInterceptor(authInterceptor!!)
//            .build()
//    }
//
//    private fun createRetrofit(): Retrofit {
//        val json = Json { ignoreUnknownKeys = true }
//
//        return Retrofit.Builder()
//            .baseUrl(BASE_URL)
//            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
//            .client(okHttpClient!!)
//            .build()
//    }
//
//    private fun checkInitialized() {
//        if (tokenStorage == null) {
//            throw IllegalStateException("ApiClient not initialized. Call init() in Application")
//        }
//    }
//
//    fun getAuthService(): AuthApi{
//        checkInitialized()
//        return retrofit!!.create(AuthApi::class.java)
//    }
//
//    fun getCommentService(): CommentApi{
//        checkInitialized()
//        return retrofit!!.create(CommentApi::class.java)
//    }
//
//    fun getDatabaseService(): DatabaseApi{
//        checkInitialized()
//        return retrofit!!.create(DatabaseApi::class.java)
//    }
//
//    fun getLogService(): LogsApi{
//        checkInitialized()
//        return retrofit!!.create(LogsApi::class.java)
//    }
//
////    fun getApi(context: Context): AuthService {
////        val token = TokenStorage(context)
////
////        val client = OkHttpClient.Builder()
////            .addInterceptor(AuthInterceptor(token.toString()))
////            .build()
////
////        val json = Json { ignoreUnknownKeys = true }
////
////        val retrofit = Retrofit.Builder()
////            .baseUrl(BASE_URL)
////            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
////            .client(client)
////            .build()
////
////        return retrofit.create(AuthService::class.java)
////    }
//}