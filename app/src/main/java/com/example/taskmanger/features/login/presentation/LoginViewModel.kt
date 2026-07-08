package com.example.taskmanger.features.login.presentation

import androidx.lifecycle.viewModelScope
import com.example.taskmanger.features.login.domain.usecase.LoginUseCase
import com.example.taskmanger.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Login screen, following MVI.
 */
@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : BaseViewModel<LoginContract.State, LoginContract.Intent, LoginContract.Effect>(
    initialState = LoginContract.State()
) {

    /**
     * Handles incoming intents from the UI.
     */
    override fun onIntent(intent: LoginContract.Intent) {
        when (intent) {
            is LoginContract.Intent.OnUsernameChanged -> {
                updateState { it.copy(username = intent.username) }
            }
            is LoginContract.Intent.OnPasswordChanged -> {
                updateState { it.copy(password = intent.password) }
            }
            LoginContract.Intent.OnLoginClicked -> {
                login()
            }
            LoginContract.Intent.OnErrorDismissed -> {
                updateState { it.copy(error = null) }
            }
        }
    }

    private fun login() {
        viewModelScope.launch {
            updateState { it.copy(isLoading = true, error = null) }
            
            loginUseCase(currentState.username, currentState.password)
                .onSuccess { user ->
                    updateState { it.copy(isLoading = false, user = user) }
                    emitEffect(LoginContract.Effect.NavigateToHome)
                }
                .onFailure { error ->
                    updateState { it.copy(isLoading = false, error = error.message) }
                }
        }
    }
}
