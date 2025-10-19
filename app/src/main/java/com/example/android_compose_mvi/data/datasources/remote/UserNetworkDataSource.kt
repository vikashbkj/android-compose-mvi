package com.example.android_compose_mvi.data.datasources.remote

import com.example.android_compose_mvi.data.models.UserItem
import com.example.android_compose_mvi.data.datasources.GetUserDataSource
import javax.inject.Inject

class UserNetworkDataSource @Inject constructor(private val userService: IUserApiService) : GetUserDataSource {

    override suspend fun getUserList(contextKey: String): List<UserItem> {
        return userService.getUsers()
    }
}