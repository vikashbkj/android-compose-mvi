package com.example.android_compose_mvi.presentation.ui.features.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.android_compose_mvi.domain.usecase.GetUserInformation
import kotlinx.coroutines.launch
import javax.inject.Inject

class UsersViewModel @Inject constructor(private val getUserInformation: GetUserInformation) : ViewModel() {

    fun getUsers() {
        viewModelScope.launch {
            getUserInformation.getUsers(true)
        }
    }
}