package com.example.rickyandmorty.network.di

import android.util.Log
import io.ktor.client.plugins.logging.Logger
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
}