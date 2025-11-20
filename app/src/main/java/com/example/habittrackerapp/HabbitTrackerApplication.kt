package com.example.habittrackerapp


import android.app.Application
import com.example.habittrackerapp.data.AppContainer
import com.example.habittrackerapp.data.AppContainerData


class HabbitTrackerApplication: Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = AppContainerData(this)
    }
}