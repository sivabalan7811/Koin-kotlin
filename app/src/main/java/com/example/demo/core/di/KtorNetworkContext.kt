package com.example.demo.core.di

import com.example.core.ktor.KtorClient
import org.koin.dsl.module
import org.koin.dsl.koinApplication


val ktorClientModule = module {
    single { KtorClient(get()) }
}

internal object KtorNetworkContext{
    var koinAp = koinApplication {
        modules(ktorClientModule)
    }.koin

}