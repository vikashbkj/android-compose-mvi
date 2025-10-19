package com.example.android_compose_mvi.di

import com.example.android_compose_mvi.presentation.MainActivity
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [NetworkModule::class, ApiServiceModule::class, RepositoryModule::class, ViewModelFactoryModule::class, ViewModelConfigModule::class])
interface AppComponent {

    @Component.Factory
    interface Factory {
        fun create(): AppComponent
    }

    fun injectMainActivity(mainActivity: MainActivity)
}