package com.example.android_compose_mvi.data.datasources

import com.example.android_compose_mvi.data.models.UserItem

interface GetUserDataSource {
    suspend fun getUserList(contextKey: String): List<UserItem>
}

interface SetUserDataSource {
    suspend fun setUserList(contextKey: String, userItems: List<UserItem>)
}