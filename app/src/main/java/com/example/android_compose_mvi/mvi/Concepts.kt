package com.example.android_compose_mvi.mvi

import kotlinx.coroutines.flow.StateFlow
import java.io.Serializable

/**
 * Represents entire state of underlying screen
 */
interface UiState

/**
 * Represents user's intention of performing an action
 */
interface UiIntent

/**
 * Navigation direction
 */
interface NavDirection: Serializable {
    fun readResolve(): Any = this
}

interface IViewModelProxy<S: UiState, I: UiIntent> {
    val state: StateFlow<S>
    val intent: (I) -> Unit
}