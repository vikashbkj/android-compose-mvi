package com.example.android_compose_mvi.presentation

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.ComponentActivity
import com.example.android_compose_mvi.di.ViewModelFactory
import javax.inject.Inject

abstract class BaseActivity: ComponentActivity() {
    @Inject
    lateinit var viewModelFactory: ViewModelFactory

    override fun onCreate(savedInstanceState: Bundle?, persistentState: PersistableBundle?) {
        val app = (application as? App)
        app?.currentActivity = this
        super.onCreate(savedInstanceState, persistentState)
    }
}