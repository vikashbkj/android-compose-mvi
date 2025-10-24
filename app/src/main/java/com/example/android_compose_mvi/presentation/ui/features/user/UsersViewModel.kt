package com.example.android_compose_mvi.presentation.ui.features.user

import androidx.lifecycle.viewModelScope
import com.example.android_compose_mvi.presentation.ui.features.user.Users.ViewState
import com.example.android_compose_mvi.presentation.ui.features.user.Users.Intent
import com.example.android_compose_mvi.presentation.ui.features.user.Users.UsersScreenNavigation
import com.example.android_compose_mvi.presentation.ui.features.user.Users.ViewState.Companion.INITIAL
import com.example.android_compose_mvi.domain.usecase.GetUserInformation
import com.example.android_compose_mvi.mvi.ReactiveComposeViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

class UsersViewModel @Inject constructor(private val getUserInformation: GetUserInformation) :
    ReactiveComposeViewModel<ViewState, Intent, UsersScreenNavigation>(INITIAL) {

    override fun process(intent: Intent, state: ViewState) {
        when (intent) {
            is Intent.OnLoad -> onLoad()
            is Intent.OnNextButtonClicked -> onNextButtonClicked()
        }
    }

    private fun onLoad() {
        viewModelScope.launch {
           val userList = getUserInformation.getUsers(true)
            val stateCopy = state.copy(userList = userList)
            state = stateCopy
        }
    }

    private fun onNextButtonClicked() {
        viewModelScope.launch {
            navigate(UsersScreenNavigation)
        }
    }
}