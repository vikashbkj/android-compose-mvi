package com.example.android_compose_mvi.presentation.ui.features.user

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.android_compose_mvi.mvi.IViewModelProxy

@Composable
fun UsersScreen(viewModelProxy: IViewModelProxy<Users.ViewState, Users.Intent>, modifier: Modifier = Modifier) {
    val TAG = "UsersScreen -->> "
    val viewState = viewModelProxy.state.collectAsStateWithLifecycle()
    val intent = viewModelProxy.intent

    Log.e(TAG, "UsersScreen: viewState :: $viewState", )
    LaunchedEffect(Unit) {
        intent(Users.Intent.OnLoad)
    }
    Column(modifier = modifier.fillMaxSize()) {
        Text(text = "Users screen")
    }
}