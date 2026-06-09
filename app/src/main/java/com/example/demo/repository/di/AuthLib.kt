package com.example.demo.repository.di

import android.app.Application
import com.example.demo.repository.repo.AuthRepo
import org.koin.dsl.module

object AuthLib {
    private var initialized = false

    fun init(application: Application){
        val dynamicModule = module {
            single { application }
        }
        AuthContext.koinAp.loadModules(listOf(dynamicModule))
        initialized = true
    }

    fun getAuthRepo(): AuthRepo {
        if(!initialized){
            throw IllegalStateException("Not Initalzied")
        }
        return AuthContext.koinAp.get()

    }
}