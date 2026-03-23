package com.example.auth.register.states

sealed interface RegisterAction {
    data class Register(val username: String, val password:String, val email:String): RegisterAction
}