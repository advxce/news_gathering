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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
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

    // Обработка навигации
    when (currentScreen) {
        Screen.Login -> {
            // Создаем ViewModel через фабрику
            val loginViewModel: LoginViewModel = viewModel(
                factory = viewModelFactory,
                key = "login_viewmodel"
            )

            LoginScreen(
                viewModel = loginViewModel,
                onNavigateToHome = { user ->
                    // Успешный логин - переходим на главный экран
                    Log.d("Navigation", "User logged in: ${user.username}")
                    currentUser = user
                    currentScreen = when (user.role.uppercase()) {
                        "ADMIN" -> Screen.Admin
                        else -> Screen.News
                    }
                },
                onNavigateToRegister = {
                    // Переход на экран регистрации
                    Log.d("Navigation", "Navigate to register")
                    currentScreen = Screen.Register
                }
            )
        }

        Screen.Register -> {
            // Пока просто возвращаемся на логин
            RegisterScreen(
                onNavigateToLogin = {
                    currentScreen = Screen.Login
                }
            )
        }

        Screen.News -> {
            // Главный экран с новостями
            NewsScreen(
                user = currentUser,
                onLogout = {
                    // Выход из системы
                    currentUser = null
                    currentScreen = Screen.Login
                },
                onNavigateToAdmin = {
                    if (currentUser?.isAdmin == true) {
                        currentScreen = Screen.Admin
                    }
                }
            )
        }

        Screen.Admin -> {
            // Админ панель
            AdminScreen(
                user = currentUser,
                onBack = {
                    currentScreen = Screen.News
                },
                onLogout = {
                    currentUser = null
                    currentScreen = Screen.Login
                }
            )
        }
    }
}

// Экран регистрации (заглушка)
@Composable
fun RegisterScreen(
    onNavigateToLogin: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Registration Screen",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onNavigateToLogin) {
                Text("Back to Login")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsScreen(
    user: UserUi?,
    onLogout: () -> Unit,
    onNavigateToAdmin: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("News") },
                actions = {
                    // Кнопка админ панели (только для админов)
                    if (user?.isAdmin == true) {
                        IconButton(onClick = onNavigateToAdmin) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "Admin Panel"
                            )
                        }
                    }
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
                    text = "Welcome ${user?.displayName ?: "User"}!",
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Role: ${user?.role ?: "USER"}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (user?.isAdmin == true)
                        MaterialTheme.colorScheme.primary
                    else
                        MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Your email: ${user?.email ?: "Not set"}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

// Админ панель (заглушка)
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

                // Админ функции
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

// Навигационные экраны
sealed class Screen {
    object Login : Screen()
    object Register : Screen()
    object News : Screen()
    object Admin : Screen()
}