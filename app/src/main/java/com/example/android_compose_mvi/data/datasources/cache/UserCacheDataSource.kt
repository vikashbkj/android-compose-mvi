package com.example.android_compose_mvi.data.datasources.cache

import com.example.android_compose_mvi.data.DataNotAvailableException
import com.example.android_compose_mvi.data.models.UserItem
import com.example.android_compose_mvi.data.datasources.GetUserDataSource
import com.example.android_compose_mvi.data.datasources.SetUserDataSource
import java.util.concurrent.ConcurrentHashMap
import javax.inject.Inject

class UserCacheDataSource @Inject constructor(): GetUserDataSource, SetUserDataSource {

    private val userItemsCache = ConcurrentHashMap<String, List<UserItem>>()
    private var hasUserItems: Boolean = false

    @Throws(Exception::class)
    override suspend fun getUserList(contextKey: String): List<UserItem> {
        synchronized(userItemsCache) {
            if (!hasUserItems) {
                throw DataNotAvailableException()
            }
            val userItems = userItemsCache[contextKey] ?: emptyList()
            return userItems
        }
    }

    override suspend fun setUserList(contextKey: String, userItems: List<UserItem>) {
        synchronized(userItemsCache) {
            userItemsCache[contextKey] = userItems
            hasUserItems = true
        }
    }
}