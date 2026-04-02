package com.example.news_gathering

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.auth.login.LoginScreen
import com.example.auth.login.viewModel.LoginViewModel
import com.example.auth.model.UserUi
import com.example.auth.register.RegisterScreen
import com.example.auth.register.viewModel.RegisterViewModel
import com.example.news.model.NewsUi
import com.example.news.screens.CreateNewsScreen
import com.example.news.screens.NewsDetailScreen
import com.example.news.screens.NewsScreen
import com.example.news.viewModel.CreateNewsViewModel
import com.example.news.viewModel.NewsViewModel
import com.example.news_gathering.Screen.*
import com.example.news_gathering.ui.theme.News_gatheringTheme
import javax.inject.Inject

class MainActivity : ComponentActivity() {

    @Inject
    lateinit var viewModelFactory: ViewModelProvider.Factory

    private lateinit var appComponent: AppComponent

    override fun onCreate(savedInstanceState: Bundle?) {

        appComponent = (application as NewsApp).appComponent
        appComponent.inject(this)

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            News_gatheringTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(
                        viewModelFactory = viewModelFactory
                    )
                }
            }
        }
    }
}

@Composable
fun AppNavigation(
    viewModelFactory: ViewModelProvider.Factory
) {

    var currentScreen by remember { mutableStateOf<Screen>(Screen.Login) }
    var currentUser by remember { mutableStateOf<UserUi?>(null) }

    when (currentScreen) {
        Login -> {
            val loginViewModel: LoginViewModel = viewModel(
                factory = viewModelFactory,
                key = "login_viewmodel"
            )

            LoginScreen(
                viewModel = loginViewModel,
                onNavigateToHome = { user ->
                    Log.d("Navigation", "User logged in: ${user.username}")
                    currentUser = user
                    currentScreen = when (user.role.uppercase()) {
                        "ADMIN" -> Admin
                        else -> News
                    }
                },
                onNavigateToRegister = {
                    Log.d("Navigation", "Navigate to register")
                    currentScreen = Register
                },
                onNavigateToHomeOffline = {
                    currentScreen = News
                }
            )
        }

        Register -> {

            val registerViewModel: RegisterViewModel = viewModel(
                factory = viewModelFactory,
                key = "register_viewmodel"
            )

            RegisterScreen(
                viewModel = registerViewModel,
                onNavigateToHome = {user->
                    currentUser = user
                    currentScreen = when (user.role.uppercase()) {
                        "ADMIN" -> Admin
                        else -> News
                    }
                },
                onNavigateToLogin = {
                    currentScreen = Login
                }
            )
        }

        is News -> {
            val newsViewModel: NewsViewModel = viewModel(
                factory = viewModelFactory,
                key = "news_viewmodel"
            )

            NewsScreen(
                viewModel = newsViewModel,
                onNavigateToDetails = {news->
                    currentScreen = Screen.NewsDetail(news)
                },
                onNavigateToCreate = {
                    currentScreen = CreateNews
                }
            )
        }

        Admin -> {
            AdminScreen(
                user = currentUser,
                onBack = {
                    currentScreen = News
                },
                onLogout = {
                    currentUser = null
                    currentScreen = Login
                }
            )
        }

        is CreateNews -> {
            val createViewModel: CreateNewsViewModel = viewModel(
                factory = viewModelFactory,
                key = "create_viewmodel"
            )

            CreateNewsScreen(
                createViewModel,
                onNavigateToNewsScreen = {
                    currentScreen = News
                },
                userId = currentUser?.id ?: -1,
                modifier = Modifier
            )
        }

        is NewsDetail -> {
            NewsDetailScreen(
                newsUi = (currentScreen as NewsDetail).news,
                onBack = {
                    currentScreen = Screen.News
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminScreen(
    user: UserUi?,
    onBack: () -> Unit,
    onLogout: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Admin Panel") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onLogout) {
                        Icon(
                            imageVector = Icons.Default.ExitToApp,
                            contentDescription = "Logout"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Admin Dashboard",
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Welcome, ${user?.displayName ?: "Admin"}!",
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(24.dp))

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    onClick = {  }
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text("Manage Users")
                    }
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    onClick = {  }
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text("Moderate News")
                    }
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    onClick = {  }
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text("System Settings")
                    }
                }
            }
        }
    }
}

sealed class Screen {
    object Login : Screen()
    object Register : Screen()
    object News : Screen()
    object Admin : Screen()
    object CreateNews: Screen()
    data class NewsDetail(val news: NewsUi): Screen()
}