package com.example.myapplication.Apllication

import android.app.Application

class MyApplication : Application() {

    companion object {
        private var instance: MyApplication? = null
        // Optional helper to get instance from anywhere
        fun getInstance(): MyApplication {
            return instance!!
        }
    }

    override fun onCreate() {
        super.onCreate()

        if (instance == null) {
            instance = this
        }


        // Initialize anything you need here
        // Example: Notification channels, SDKs, etc.
    }
}