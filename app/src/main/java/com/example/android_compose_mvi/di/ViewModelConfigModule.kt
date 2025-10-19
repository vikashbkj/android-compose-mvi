package com.example.android_compose_mvi.di

import androidx.lifecycle.ViewModel
import com.example.android_compose_mvi.presentation.ui.features.user.UsersViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
abstract class ViewModelConfigModule {

    @Binds
    @IntoMap
    @ViewModelKey(UsersViewModel::class)
    abstract fun bindUsersViewModel(usersViewModel: UsersViewModel): ViewModel
}