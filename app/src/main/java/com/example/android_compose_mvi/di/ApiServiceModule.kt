package com.example.android_compose_mvi.di

import com.example.android_compose_mvi.data.datasources.remote.IUserApiService
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
object ApiServiceModule {

    @Singleton
    @Provides
    fun provideUserApiService(retrofit: Retrofit): IUserApiService {
        return retrofit.create(IUserApiService::class.java)
    }
}