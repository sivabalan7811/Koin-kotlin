package com.example.core.ktor

import android.app.Application
import android.util.Log
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.accept
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import java.util.logging.Logger

class KtorClient(val application: Application ) {

    var httpClient = HttpClient(OkHttp){
        install(ContentNegotiation){
            json(Json {
                prettyPrint =true
                isLenient = true
                encodeDefaults = true
                ignoreUnknownKeys =true
                coerceInputValues = true
            })
        }
        install(Logging){
            logger = object :  io.ktor.client.plugins.logging.Logger {
                override fun log(message: String) {
                    Log.d("NetworkCall", message)
                }

            }
        }
        install(HttpTimeout){
            socketTimeoutMillis = 30_000
            requestTimeoutMillis = 30_000
            connectTimeoutMillis = 30_000

        }
        defaultRequest {
            url("https://jsonplaceholder.typicode.com/")
            contentType(ContentType.Application.Json)
            accept(ContentType.Application.Json)
        }
    }

    private fun updateURL(url:String){
        httpClient =httpClient.config {
            defaultRequest {
                url(url)
            }
        }
    }
}