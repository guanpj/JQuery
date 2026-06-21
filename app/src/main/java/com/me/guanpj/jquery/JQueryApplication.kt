package com.me.guanpj.jquery

import android.app.Application
import android.content.Context

class JQueryApplication : Application() {
    companion object {
        private lateinit var appContext: Application

        val context : Context?
            get() = appContext.applicationContext
    }

    override fun onCreate() {
        super.onCreate()
        appContext = this
    }
}