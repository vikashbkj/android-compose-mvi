package com.example.android_compose_mvi.data.repositories

import com.example.android_compose_mvi.data.models.UserItem
import com.example.android_compose_mvi.data.datasources.cache.UserCacheDataSource
import com.example.android_compose_mvi.data.datasources.local.UserLocalDataSource
import com.example.android_compose_mvi.data.datasources.remote.UserNetworkDataSource
import com.example.android_compose_mvi.domain.IUserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val cacheDataSource: UserCacheDataSource,
    private val localDataSource: UserLocalDataSource,
    private val networkDataSource: UserNetworkDataSource
) : IUserRepository {

    override suspend fun getUsers(preferCache: Boolean): List<UserItem> {
        return dataGetter(
            preferCache = preferCache,
            getMemCacheDataFunction = {
                cacheDataSource.getUserList("")
            },
            getDiskDataFunction = {
                localDataSource.getUserList("")
            },
            getNetworkDataFunction = {
                networkDataSource.getUserList("")
            },
            postDataFunction = {
                cacheDataSource.setUserList("", it)
                localDataSource.setUserList("", it)
            })
    }
}