package com.example.demo.core.di

import android.app.Application
import com.example.core.ktor.KtorClient
import org.koin.dsl.module

object KtorNetworkLib {
    private var initialized = false

    fun init(application: Application){
        val dynamicModule = module {
            single { application }
        }
        KtorNetworkContext.koinAp.loadModules(listOf(dynamicModule))
        initialized = true
    }

    fun getKtorClient(): KtorClient{
        if(!initialized){
            throw IllegalStateException("Not Initalzied")
        }
        return KtorNetworkContext.koinAp.get()

    }
}