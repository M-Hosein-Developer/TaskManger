package com.example.taskmanger.features.login.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taskmanger.features.login.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Login screen, following MVI.
 */
@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(LoginContract.State())
    val state: StateFlow<LoginContract.State> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<LoginContract.Effect>()
    val effect: SharedFlow<LoginContract.Effect> = _effect.asSharedFlow()

    /**
     * Handles incoming intents from the UI.
     */
    fun onIntent(intent: LoginContract.Intent) {
        when (intent) {
            is LoginContract.Intent.OnUsernameChanged -> {
                _state.update { it.copy(username = intent.username) }
            }
            is LoginContract.Intent.OnPasswordChanged -> {
                _state.update { it.copy(password = intent.password) }
            }
            LoginContract.Intent.OnLoginClicked -> {
                login()
            }
            LoginContract.Intent.OnErrorDismissed -> {
                _state.update { it.copy(error = null) }
            }
        }
    }

    private fun login() {
        val currentState = _state.value
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            
            loginUseCase(currentState.username, currentState.password)
                .onSuccess { user ->
                    _state.update { it.copy(isLoading = false, user = user) }
                    _effect.emit(LoginContract.Effect.NavigateToHome)
                }
                .onFailure { error ->
                    _state.update { it.copy(isLoading = false, error = error.message) }
                }
        }
    }
}
