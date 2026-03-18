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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.currentCompositionContext
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.data.entity.UserEntity
import com.example.data.repository.UserRepository
import com.example.network.api.AuthApi
import com.example.network.api.CommentApi
import com.example.network.api.DatabaseApi
import com.example.network.api.LogsApi
import com.example.network.api.NewsApi
import com.example.network.api.UserApi
import com.example.network.dto.auth.LoginBody
import com.example.network.dto.comment.CommentBody
import com.example.network.dto.comment.CommentDTO
import com.example.network.dto.database.CleanupLogsBody
import com.example.network.dto.log.LogDTO
import com.example.network.dto.user.UserDTO
import com.example.network.utils.TokenStorage
import com.example.news_gathering.ui.theme.News_gatheringTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class MainActivity : ComponentActivity() {

    // Инжектим зависимости прямо в Activity
    @Inject
    lateinit var authApi: AuthApi

    @Inject
    lateinit var commentApi: CommentApi

    @Inject
    lateinit var databaseApi: DatabaseApi

    @Inject
    lateinit var logsApi: LogsApi

    @Inject
    lateinit var newsApi: NewsApi

    @Inject
    lateinit var tokenStorage: TokenStorage

    @Inject
    lateinit var userApi: UserApi

    @Inject
    lateinit var userRepository: UserRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        // Инжектим зависимости ДО super.onCreate
        (application as NewsApp).appComponent.inject(this)

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            News_gatheringTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Передаем инжектнутые зависимости в Composable
                    Greeting(
                        authApi = authApi,
                        commentApi = commentApi,
                        databaseApi = databaseApi,
                        logsApi = logsApi,
                        userApi = userApi,
                        newsApi = newsApi,
                        tokenStorage = tokenStorage,
                        userRepository = userRepository,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(
    authApi: AuthApi,
    commentApi: CommentApi,
    databaseApi: DatabaseApi,
    logsApi: LogsApi,
    userApi:UserApi,
    newsApi: NewsApi,
    userRepository:UserRepository,
    tokenStorage: TokenStorage,
    modifier: Modifier = Modifier
) {
    var result by remember { mutableStateOf<String?>(null) }
    val users by userRepository.getAllUsers()
        .collectAsState(initial = emptyList())

    LaunchedEffect(Unit) {
        // Проверим, есть ли пользователи в БД напрямую
        val dbUsers = userRepository.getAllUsers().first()
        Log.i("DB_CHECK", "Пользователей в БД при старте: ${dbUsers.size}")
    }


    // Отдельный эффект для отслеживания изменений
    LaunchedEffect(users) {
        // Этот код выполняется каждый раз, когда users меняется
        if (users.isNotEmpty()) {
            Log.i("users", "Пользователи загружены: ${users.size}")
            // Теперь можно делать что-то с пользователями
        }
    }

    LaunchedEffect(Unit) {
        try {
            // 1. Логинимся
            val loginResponse = authApi.login(LoginBody("new_dima", "1111"))

            // Сохраняем токен
            tokenStorage.saveToken(loginResponse.token)
            result = "✅ Логин успешен, токен сохранен"
            val savedToken = tokenStorage.getToken()
            Log.i("AUTH", "Retrieved token: ${savedToken?.take(20)}...")
            delay(500)

            try {
                val dbUsers = userRepository.createUser(UserEntity(
                    username = "dima228ProMaxауцаау1337",
                    email = "sommауцаe@gmail.com",
                    roleId = 3,
                    name = "Dima333"))
                Log.i("DB_CHECK", "добавлен пользователь: ${dbUsers}")
            } catch (t: Exception){
                Log.i("DB_CHECK", "cant create user: ${t}")
            }

            val userResponse = userApi.createUser(UserDTO(
                username = "dima228ProMaxауцаау1337",
                email = "sommауцаe@gmail.com",
                roleId = 3,
                name = "Dima333"
            ))

            if(userResponse.isSuccessful){
                Log.i("DB_CHECK", "добавлен пользователь remote: ${userResponse.body()}")
            } else{
                Log.i("DB_CHECK", "cant create user")
            }
            // 2. Создаем комментарий
//            val commentsResponse = commentApi.createComment(
//                CommentBody(1, 1, "new comment 2.0")
//            )
//
//            if (commentsResponse.isSuccessful) {
//                result = "✅ Комментарий создан"
//                Log.i("SUCCESS", "Комментарий: ${commentsResponse.body()}")
//            } else {
//                result = "❌ Ошибка комментария: ${commentsResponse.code()}"
//            }
//
//            // 3. Очищаем логи
//            databaseApi.cleanupLogs(CleanupLogsBody(20))
//
//            // 4. Создаем лог
//            val logResponse = logsApi.createLog(
//                LogDTO(
//                    userId = 1,
//                    action = "ADD_NEWS",
//                    entityType = "news",
//                    entityId = 1
//                )
//            )
//
//            if (logResponse.isSuccessful) {
//                Log.i("LOG", "Лог создан: ${logResponse.body()}")
//            }
//
//
//            val newsResponse = newsApi.getAllNews()
//
//            if(newsResponse.isSuccessful){
//                val newsBody = newsResponse.body()
//                Log.i("news", "${newsBody}")
//            }


        } catch (e: Exception) {
            result = "❌ Ошибка: ${e.message}"
            Log.e("ERROR", "Ошибка", e)
        }
    }

    Column(modifier = modifier.padding(16.dp)) {



        Text(text = "Тест Dagger DI")
        result?.let {
            Text(text = it, modifier = Modifier.padding(top = 16.dp))
        }
    }
}