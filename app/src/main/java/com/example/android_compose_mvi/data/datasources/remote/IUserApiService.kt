package com.example.android_compose_mvi.data.datasources.remote

import com.example.android_compose_mvi.data.models.UserItem
import retrofit2.http.GET

interface IUserApiService {
    @GET("/users")
    suspend fun getUsers(): List<UserItem>
}