package com.example.volunteer.gate

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("tent-checkin-scan", "engine ready=$ok ($message)") }
    }
}
