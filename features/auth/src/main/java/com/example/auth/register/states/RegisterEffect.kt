package com.example.auth.register.states

import com.example.auth.model.UserUi

sealed interface RegisterEffect {
    data class NavigateToHome(val user: UserUi): RegisterEffect
    data class ShowError(val msg: String): RegisterEffect
    object NavigateToLogin: RegisterEffect
}