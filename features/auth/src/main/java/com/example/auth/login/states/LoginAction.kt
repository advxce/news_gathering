package com.example.auth.login.states

sealed class LoginAction {
    data class Login(val username: String, val password:String): LoginAction()
    object NavigateToRegister : LoginAction()
}