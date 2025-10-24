package com.example.android_compose_mvi.presentation.ui.features

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.android_compose_mvi.presentation.ui.RootNavGraph
import com.example.android_compose_mvi.presentation.ui.RootTopAppBar

@Composable
fun RootScaffold(navHostController: NavHostController, viewModelFactory: ViewModelProvider.Factory) {
    val navBackStackEntry by navHostController.currentBackStackEntryAsState()
    Scaffold(
        topBar = {  },
        bottomBar = { }
    ) { innerPadding ->
        RootNavGraph(navHostController, viewModelFactory, Modifier.padding(innerPadding))
    }
}