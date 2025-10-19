package com.example.android_compose_mvi.presentation

import android.app.Application
import com.example.android_compose_mvi.di.DaggerAppComponent

class App: Application() {
    private val appComponent by lazy { DaggerAppComponent.factory().create() }

    override fun onCreate() {
        super.onCreate()
    }
}