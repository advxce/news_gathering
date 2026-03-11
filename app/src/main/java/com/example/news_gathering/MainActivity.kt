package com.example.news_gathering

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.currentCompositionContext
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.network.api.AuthApi
import com.example.network.api.CommentApi
import com.example.network.api.DatabaseApi
import com.example.network.api.LogsApi
import com.example.network.dto.auth.LoginBody
import com.example.network.dto.comment.CommentBody
import com.example.network.dto.comment.CommentDTO
import com.example.network.dto.database.CleanupLogsBody
import com.example.network.dto.log.LogDTO
import com.example.news_gathering.ui.theme.News_gatheringTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            News_gatheringTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var api by remember { mutableStateOf<CommentApi?>(null) }
    var databaseApi by remember { mutableStateOf<DatabaseApi?>(null) }
    var authApi by remember { mutableStateOf<AuthApi?>(null) }
    var result by remember { mutableStateOf<String?>(null) }
    var logApi by remember { mutableStateOf<LogsApi?>(null) }

    LaunchedEffect(Unit) {
        try {
            // Инициализация
            authApi = ApiClient.getAuthService()
            api = ApiClient.getCommentService()
            databaseApi = ApiClient.getDatabaseService()
            logApi = ApiClient.getLogService()

            // 1. СНАЧАЛА ЛОГИНИМСЯ И СОХРАНЯЕМ ТОКЕН
            val loginResponse = authApi!!.login(LoginBody("new_dima", "1111"))

            // ✅ СОХРАНЯЕМ ТОКЕН!
            ApiClient.saveToken(loginResponse.token)

            result = "✅ Логин успешен, токен сохранен"

            // 2. ТЕПЕРЬ ДЕЛАЕМ ЗАПРОС С ТОКЕНОМ
            val commentsResponse = api!!.createComment(
                CommentBody(
                    1,
                    1,
                    "new comment 2.0"
                )
            )

            if (commentsResponse.isSuccessful) {
                val comments = commentsResponse.body()
                result = "✅ Комментарии загружены: ${comments ?: 0}"
                Log.i("SUCCESS", "Комментарии: $comments")
            } else {
                result = "❌ Ошибка загрузки комментариев: ${commentsResponse.code()}"
            }

             databaseApi!!.cleanupLogs(
                CleanupLogsBody(
                    20
                )
            )
//            if(databaseResponse.isSuccessful){
//                val request = databaseResponse.body()
//                Log.i("databaseApi", "$request")
//            } else
//                Log.i("databaseApi", "no data")


            val logResponse = logApi!!.createLog(
                LogDTO(
                    userId = 1,
                    action = "ADD_NEWS",
                    entityType = "news",
                    entityId = 1
                )
            )

            if(logResponse.isSuccessful){
                val responseLog = logResponse.body()
                Log.i("log", "$responseLog")
            } else
                Log.i("log", "cant create")

        } catch (e: Exception) {
            result = "❌ Ошибка: ${e.message}"
            Log.e("ERROR", "Ошибка", e)
        }
    }


    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "Hello $name!")
        result?.let {
            Text(text = it, modifier = Modifier.padding(top = 16.dp))
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    News_gatheringTheme {
        Greeting("Android")
    }
}