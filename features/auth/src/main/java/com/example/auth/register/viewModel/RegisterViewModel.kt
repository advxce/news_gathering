package com.example.auth.register.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.auth.mapper.toUi
import com.example.auth.register.states.RegisterAction
import com.example.auth.register.states.RegisterEffect
import com.example.auth.register.states.RegisterState
import com.example.domain.usecase.RegisterUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<RegisterState>(RegisterState.Idle)
    val state: StateFlow<RegisterState>
        get() = _state.asStateFlow()

    private val _effect = MutableSharedFlow<RegisterEffect>()
    val effect: SharedFlow<RegisterEffect>
        get() = _effect.asSharedFlow()

    fun handleAction(action: RegisterAction) {
        when (action) {
            is RegisterAction.Register -> register(
                action.username,
                action.password,
                action.email
            )
        }
    }

    fun navigateToLogin() {
        viewModelScope.launch {
            _effect.emit(RegisterEffect.NavigateToLogin)
        }
    }

    private fun register(username: String, password: String, email: String) {
        viewModelScope.launch {
            _state.value = RegisterState.Loading
            val user = registerUseCase(username, password, email)
            _state.value = user.fold(
                onSuccess = { user ->
                    val userUi = user.toUi()
                    _effect.emit(RegisterEffect.NavigateToHome(userUi))
                    RegisterState.Success(userUi)
                },
                onFailure = { error ->
                    _effect.emit(RegisterEffect.ShowError(error.message ?: "Register was failed"))
                    RegisterState.Error(error.message ?: "Register was failed")
                }
            )
        }
    }

    fun resetState() {
        _state.value = RegisterState.Idle
    }

}