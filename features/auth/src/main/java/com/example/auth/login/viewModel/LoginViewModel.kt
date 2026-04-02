package com.example.auth.login.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.auth.login.states.LoginAction
import com.example.auth.login.states.LoginEffect
import com.example.auth.login.states.LoginState
import com.example.auth.mapper.toUi
import com.example.auth.model.UserUi
import com.example.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
): ViewModel() {

    private val _state = MutableStateFlow<LoginState>(LoginState.Idle)
    val state: StateFlow<LoginState> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<LoginEffect>()
    val effect: SharedFlow<LoginEffect> = _effect.asSharedFlow()

    private val _userId = MutableStateFlow<Long?>(null)
    val userId: StateFlow<Long?>
        get() = _userId.asStateFlow()

    fun handleAction(action: LoginAction){
        when(action){
            is LoginAction.Login -> {
                login(action.username, action.password)
            }
        }
    }

    fun navigateToRegister() {
        viewModelScope.launch {
            _effect.emit(LoginEffect.NavigateToRegister)
        }
    }

    fun navigateToHomeOffline(){
        viewModelScope.launch {
            _effect.emit(LoginEffect.NavigateToHomeOffline)
        }
    }
    private fun login(username: String, password: String) {
        viewModelScope.launch {
            _state.value = LoginState.Loading

            val result = loginUseCase(username, password)

            _state.value = result.fold(
                onSuccess = { user ->
                    val userUi = user.toUi()
                    _userId.value = userUi.id
                    _effect.emit(LoginEffect.NavigateToHome(userUi))
                    LoginState.Success(userUi)
                },
                onFailure = { error ->
                    _effect.emit(LoginEffect.ShowError(error.message ?: "Login failed"))
                    LoginState.Error(error.message ?: "Login failed")

                }
            )
        }
    }
    fun resetState() {
        _state.value = LoginState.Idle
    }
}