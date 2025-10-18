package com.example.android_compose_mvi.domain.usecase

import com.example.android_compose_mvi.domain.IUserRepository
import com.example.android_compose_mvi.domain.model.UserInfo

/**
 * Use case has to be named according to its usage
 * All user related operations should be defined in this class including getting and posting information to network
 */
class GetUserInformation(private val userRepository: IUserRepository) {

    suspend fun getUsers(preferCache: Boolean): List<UserInfo> {
        val userItems = userRepository.getUsers(preferCache = preferCache)
        return userItems.map { UserInfo(name = it.name, email = it.email, phone = it.phone) }
    }
}