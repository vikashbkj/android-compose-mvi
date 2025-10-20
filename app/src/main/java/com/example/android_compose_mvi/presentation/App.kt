package com.example.android_compose_mvi.presentation

import android.app.Application
import com.example.android_compose_mvi.di.DaggerAppComponent

class App : Application() {
    private var _currentActivity: BaseActivity? = null
    var currentActivity: BaseActivity?
        get() = _currentActivity
        set(value){
            this._currentActivity = value
        }
    val appComponent by lazy { DaggerAppComponent.factory().create() }

    override fun onCreate() {
        super.onCreate()
    }
}