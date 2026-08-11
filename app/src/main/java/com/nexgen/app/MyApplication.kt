package com.nexgen.app

import android.app.Application
import com.google.android.gms.ads.MobileAds
import com.nexgen.app.app.utils.PreferencesUtil

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        // Initialize preferences
        PreferencesUtil(this)

        // Initialize Google Mobile Ads SDK
        MobileAds.initialize(this) {}

        // Add other global initializations if needed
    }
}
