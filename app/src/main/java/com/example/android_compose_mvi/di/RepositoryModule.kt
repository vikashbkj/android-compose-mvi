package com.example.android_compose_mvi.di

import com.example.android_compose_mvi.data.repositories.UserRepositoryImpl
import com.example.android_compose_mvi.domain.IUserRepository
import dagger.Binds
import dagger.Module

@Module
abstract class RepositoryModule {

    @Binds
    abstract fun bindUserRepository(userRepositoryImpl: UserRepositoryImpl): IUserRepository
}