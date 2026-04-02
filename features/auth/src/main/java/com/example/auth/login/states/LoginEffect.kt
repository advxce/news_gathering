package com.example.auth.login.states

import com.example.auth.model.UserUi
import com.example.domain.model.User

sealed interface LoginEffect {
    data class NavigateToHome(val user: UserUi): LoginEffect
    data class ShowError(val msg: String): LoginEffect
    object NavigateToRegister: LoginEffect
    object NavigateToHomeOffline: LoginEffect
}