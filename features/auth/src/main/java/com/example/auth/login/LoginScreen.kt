package com.example.auth.login

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.auth.utilScreen.ErrorScreen
import com.example.auth.login.states.LoginAction.*
import com.example.auth.login.states.LoginEffect
import com.example.auth.login.states.LoginState
import com.example.auth.login.viewModel.LoginViewModel
import com.example.auth.model.UserUi
import com.example.auth.utilScreen.LoadingScreen

@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    onNavigateToHome: (UserUi) -> Unit,
    onNavigateToRegister: () -> Unit,
    onNavigateToHomeOffline: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val userId by viewModel.userId.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is LoginEffect.NavigateToHome -> {
                    onNavigateToHome(effect.user)
                    viewModel.resetState()
                }
                is LoginEffect.NavigateToRegister -> onNavigateToRegister()
                is LoginEffect.ShowError -> {
                    // Показать Snackbar
                }

                LoginEffect.NavigateToHomeOffline -> onNavigateToHomeOffline()
            }
        }
    }

    when (state) {
        LoginState.Loading -> LoadingScreen()
        is LoginState.Error -> ErrorScreen(
            message = (state as LoginState.Error).msg,
            onRetry = {
                viewModel.resetState()
            },
            onOfflinePage = {
                viewModel.navigateToHomeOffline()
            })
        LoginState.Idle -> LoginForm(
            onLogin = { username, password ->
                viewModel.handleAction(Login(username, password))
            },
            onRegisterClick = {
                viewModel.navigateToRegister()
            },
        )
        is LoginState.Success -> {}
    }
}



