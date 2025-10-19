package com.example.android_compose_mvi.data.datasources.local

import com.example.android_compose_mvi.data.models.UserItem
import com.example.android_compose_mvi.data.datasources.GetUserDataSource
import com.example.android_compose_mvi.data.datasources.SetUserDataSource
import javax.inject.Inject

class UserLocalDataSource @Inject constructor(): GetUserDataSource, SetUserDataSource {

    @Throws(Exception::class)
    override suspend fun getUserList(contextKey: String): List<UserItem> {
        throw UnsupportedOperationException()
    }

    @Throws(Exception::class)
    override suspend fun setUserList(contextKey: String, userItems: List<UserItem>) {
        throw UnsupportedOperationException()
    }
}