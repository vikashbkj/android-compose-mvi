package com.example.android_compose_mvi.di

import dagger.Component

@Component(modules = [NetworkModule::class, ApiServiceModule::class, RepositoryModule::class])
interface AppComponent {

    @Component.Factory
    interface Factory {
        fun create(): AppComponent
    }
}