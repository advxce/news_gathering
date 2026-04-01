package com.example.auth.register

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.auth.model.UserUi
import com.example.auth.register.viewModel.RegisterViewModel
import androidx.compose.runtime.getValue
import com.example.auth.register.states.RegisterAction
import com.example.auth.register.states.RegisterEffect
import com.example.auth.register.states.RegisterState
import com.example.auth.utilScreen.ErrorScreen
import com.example.auth.utilScreen.LoadingScreen

@Composable
fun RegisterScreen(
    viewModel: RegisterViewModel,
    onNavigateToHome: (UserUi) -> Unit,
    onNavigateToLogin: () -> Unit
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect->
            when(effect){
                is RegisterEffect.NavigateToHome -> {
                    onNavigateToHome(effect.user)
                    viewModel.resetState()
                }
                RegisterEffect.NavigateToLogin -> onNavigateToLogin()
                is RegisterEffect.ShowError -> {

                }
            }
        }
    }

    when(state){                                                                                                                                                                                                        
        RegisterState.Idle -> {
            RegisterForm(
                onRegister = {username, password, email ->
                    viewModel.handleAction(RegisterAction.Register(username, password, email))
                },
                onLoginClick = {
                    viewModel.navigateToLogin()
                }
            )
        }
        RegisterState.Loading ->{
            LoadingScreen()
        }
        is RegisterState.Error ->{
            ErrorScreen(
                message = (state as RegisterState.Error).msg,
                onRetry = {
                    viewModel.resetState()
                },
                onOfflinePage = {})
        }
    }

}