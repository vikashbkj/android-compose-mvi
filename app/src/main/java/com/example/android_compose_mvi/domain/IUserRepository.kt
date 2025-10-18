package com.example.android_compose_mvi.domain

import com.example.android_compose_mvi.data.models.UserItem

interface IUserRepository {
    suspend fun getUsers(preferCache: Boolean): List<UserItem>
}