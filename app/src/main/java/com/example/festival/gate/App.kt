package com.example.festival.gate

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("tent-gate-scanner", "engine ready=$ok ($message)") }
    }
}
