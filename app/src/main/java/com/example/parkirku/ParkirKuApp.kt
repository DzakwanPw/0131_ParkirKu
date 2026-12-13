package com.example.parkirku

import android.app.Application
import com.example.parkirku.repositori.ContainerApp
import com.example.parkirku.repositori.ContainerDataApp

class ParkirKuApp : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = ContainerDataApp()
    }
}