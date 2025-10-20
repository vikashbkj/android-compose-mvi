package com.example.android_compose_mvi.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavHostController
import com.example.android_compose_mvi.mvi.provideViewModelProxy
import com.example.android_compose_mvi.presentation.ui.features.user.Users
import com.example.android_compose_mvi.presentation.ui.features.user.UsersScreen
import com.example.android_compose_mvi.presentation.ui.features.user.UsersViewModel

@Composable
fun RootNavGraph(
    navHostController: NavHostController,
    viewModelFactory: ViewModelProvider.Factory,
    modifier: Modifier = Modifier
) {
    val viewModelStoreOwner = LocalViewModelStoreOwner.current ?: return

    NavHost(navController = navHostController, startDestination = Users.UsersScreenNavigation) {
        composable<Users.UsersScreenNavigation> {
            val viewModelProxy = provideViewModelProxy(viewModelStoreOwner, UsersViewModel::class, viewModelFactory)
            UsersScreen(viewModelProxy, modifier)
        }
    }
}