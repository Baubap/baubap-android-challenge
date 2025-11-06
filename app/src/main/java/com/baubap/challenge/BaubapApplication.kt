package com.baubap.challenge

import android.app.Application
import com.baubap.challenge.di.dataModule
import com.baubap.challenge.di.domainModule
import com.baubap.challenge.di.presentationModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class BaubapApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@BaubapApplication)
            modules(
                dataModule,
                domainModule,
                presentationModule
            )
        }
    }
}
