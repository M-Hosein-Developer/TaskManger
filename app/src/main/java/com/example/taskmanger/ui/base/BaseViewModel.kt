package com.example.taskmanger.ui.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Base ViewModel class that handles MVI State and Effects.
 *
 * @param STATE The type representing the UI state.
 * @param INTENT The type representing user intents.
 * @param EFFECT The type representing one-off side effects.
 * @property initialState The initial state of the UI.
 */
abstract class BaseViewModel<STATE, INTENT, EFFECT>(
    initialState: STATE
) : ViewModel() {

    private val _state = MutableStateFlow(initialState)
    val state: StateFlow<STATE> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<EFFECT>()
    val effect: SharedFlow<EFFECT> = _effect.asSharedFlow()

    /**
     * Current value of the UI state.
     */
    protected val currentState: STATE
        get() = _state.value

    /**
     * Handles incoming intents from the UI.
     * To be implemented by subclasses.
     */
    abstract fun onIntent(intent: INTENT)

    /**
     * Updates the UI state.
     */
    protected fun updateState(reducer: (STATE) -> STATE) {
        _state.update(reducer)
    }

    /**
     * Emits a one-off side effect.
     */
    protected fun emitEffect(effect: EFFECT) {
        viewModelScope.launch {
            _effect.emit(effect)
        }
    }
}
