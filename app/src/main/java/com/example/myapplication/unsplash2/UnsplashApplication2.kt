package com.example.myapplication.unsplash2

import android.app.Application
import com.example.myapplication.upsplash.UnsplashServiceLocator

class UnsplashApplication2 : Application(){
    override fun onCreate() {
        super.onCreate()
        UnsplashServiceLocator2.withunit(this)
    }
}