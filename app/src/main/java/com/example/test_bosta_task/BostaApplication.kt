package com.example.test_bosta_task

import android.app.Application
import android.content.res.Configuration
import com.example.test_bosta_task.data.utils.NetworkConnectionChecker
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class BostaApplication : Application(){
    @Inject
    lateinit var networkConnectionChecker: NetworkConnectionChecker

    override fun onCreate() {
        super.onCreate()
        networkConnectionChecker.startChecker()
    }
}
