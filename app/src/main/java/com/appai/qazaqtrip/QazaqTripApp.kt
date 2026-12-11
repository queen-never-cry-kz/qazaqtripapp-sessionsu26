package com.appai.qazaqtrip

import android.app.Application

class QazaqTripApp : Application() {

    override fun onCreate() {
        super.onCreate()

        ThemeManager.applyTheme(this)
    }
}