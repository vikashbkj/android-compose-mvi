package com.example.android_compose_mvi.presentation.ui

import androidx.annotation.DrawableRes
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController
import com.example.android_compose_mvi.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RootTopAppBar(navHostController: NavHostController, titleText: String, @DrawableRes navigationIconResId: Int? = null) {
    TopAppBar(
        title = { Text(text = titleText) },
        navigationIcon = {
            IconButton(onClick = {
                if (navigationIconResId == R.drawable.ic_back_arrow) {
                    navHostController.popBackStack()
                }
            }) {
                navigationIconResId?.let {
                    Icon(
                        painter = painterResource(id = it),
                        contentDescription = null
                    )
                }
            }
        }
    )
}