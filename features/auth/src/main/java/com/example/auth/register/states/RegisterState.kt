package com.example.auth.register.states

import com.example.auth.model.UserUi

interface RegisterState {
    object Idle: RegisterState
    object Loading: RegisterState
    data class Success(val userUi: UserUi): RegisterState
    data class Error(val msg: String): RegisterState
}