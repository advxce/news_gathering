package com.example.auth.login.states

sealed interface LoginAction {
    data class Login(val username: String, val password:String): LoginAction
}