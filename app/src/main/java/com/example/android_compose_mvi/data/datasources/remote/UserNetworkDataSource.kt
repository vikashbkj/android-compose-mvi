package com.example.android_compose_mvi.data.datasources.remote

import com.example.android_compose_mvi.data.models.UserItem
import com.example.android_compose_mvi.data.datasources.GetUserDataSource

class UserNetworkDataSource(private val userService: IUserService): GetUserDataSource {

    override suspend fun getUserList(contextKey: String): List<UserItem> {
        return userService.getUsers()
    }
}