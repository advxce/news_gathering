package com.example.auth.login.states

import com.example.auth.model.UserUi
import com.example.domain.model.User

sealed class LoginState {
    object Idle: LoginState()
    object Loading: LoginState()
    data class Success(val user: UserUi): LoginState()
    data class Error(val msg: String): LoginState()
}