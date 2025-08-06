package com.example.mylifecodingtest

import android.app.Application
import com.example.mylifecodingtest.data.di.datalayerModule
import com.example.mylifecodingtest.domain.di.domainLayer
import com.example.mylifecodingtest.presintation.di.presintationLayer
import dagger.hilt.android.HiltAndroidApp
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

@HiltAndroidApp
class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@MyApplication)
            modules(datalayerModule, domainLayer, presintationLayer)
        }
    }

}