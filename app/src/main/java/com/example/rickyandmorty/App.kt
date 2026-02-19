package com.example.rickyandmorty

import android.app.Application
import com.example.rickyandmorty.data.di.dataModule
import com.example.rickyandmorty.domain.di.domainModule
import com.example.rickyandmorty.network.di.networkModule
import com.example.rickyandmorty.ui.di.uiModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(androidContext = this@App)
            androidLogger(level = Level.DEBUG)

            modules(networkModule, dataModule, domainModule, uiModule)
        }
    }
}