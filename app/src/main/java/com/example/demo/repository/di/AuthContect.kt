package com.example.demo.repository.di


import com.example.demo.repository.repo.AuthRepo
import com.example.demo.userui.viewmodels.UserViewModel
import org.koin.dsl.module
import org.koin.dsl.koinApplication
val AuthModule = module {
    single { AuthRepo(get()) }
}


internal object AuthContext{
    var koinAp = koinApplication {
        modules(AuthModule)
    }.koin

}