package com.example.demo

import android.app.Application
import com.example.demo.core.di.KtorNetworkLib
import com.example.demo.repository.di.AuthLib

class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        KtorNetworkLib.init(this)
        AuthLib.init(this)
    }
}