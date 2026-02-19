package com.example.rickyandmorty.network.di

import android.util.Log
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.qualifier.named
import org.koin.dsl.module

val networkModule = module {
    single(qualifier = named(name = "baseUrl")) { "https://rickandmortyapi.com/api/" }

    single {
        Json {
            isLenient = true
            ignoreUnknownKeys = true
            prettyPrint = true
            encodeDefaults = false
            explicitNulls = false
        }
    }

    single<Logger> {
        object : Logger {
            override fun log(message: String) {
                Log.d("KTOR CLIENT", message)
            }
        }
    }

    single {
        HttpClient(OkHttp) { // or Android engine
            defaultRequest {
                url(get<String>(named("baseUrl")))
            }
            install(ContentNegotiation) {
                json(get())
            }
            install(Logging) {
                logger = get()
                level = LogLevel.ALL
            }
        }
    }
}