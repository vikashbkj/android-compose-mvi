package com.example.android_compose_mvi.presentation.ui.features.user

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.android_compose_mvi.mvi.IViewModelProxy

@Composable
fun UsersScreen(viewModelProxy: IViewModelProxy<Users.ViewState, Users.Intent>, modifier: Modifier = Modifier) {
    val TAG = "UsersScreen -->> "
    val viewState by viewModelProxy.state.collectAsStateWithLifecycle()
    val intent = viewModelProxy.intent

    Log.e(TAG, "UsersScreen: viewState :: $viewState")
    LaunchedEffect(Unit) {
        intent(Users.Intent.OnLoad)
    }
    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(
            items = viewState.userList,
            key = { userInfo-> userInfo.id}
        ) { userInfoData ->
            Column(modifier = Modifier.fillParentMaxWidth().padding(horizontal = 16.dp)) {
                Spacer(modifier = Modifier.height(24.dp))

                Text(text = userInfoData.name)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = userInfoData.email)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = userInfoData.phone)
            }
        }
    }
}