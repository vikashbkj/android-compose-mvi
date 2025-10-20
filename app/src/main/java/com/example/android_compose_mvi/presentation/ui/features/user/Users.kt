package com.example.android_compose_mvi.presentation.ui.features.user

import com.example.android_compose_mvi.mvi.NavDirection
import com.example.android_compose_mvi.mvi.UiIntent
import com.example.android_compose_mvi.mvi.UiState

interface Users {
    data class ViewState(val isLoading: Boolean= false): UiState {
        companion object {
            val INITIAL = ViewState()
        }
    }

    sealed class Intent: UiIntent {
        data object OnLoad: Intent()
        data object OnNextButtonClicked: Intent()
    }

    data object UsersScreenNavigation: NavDirection
}