package com.example.myapplication.unsplash3koin

import android.app.Application
import com.example.myapplication.unsplash3koin.di.bindModule
import com.example.myapplication.unsplash3koin.di.network
import com.example.myapplication.unsplash3koin.di.repositoryModule
import com.example.myapplication.unsplash3koin.di.share
import com.example.myapplication.unsplash3koin.di.viewmodelModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin


//class UnsplashApplication3: Application() {
//    override fun onCreate() {
//        super.onCreate()
//        UnsplashServiceLocator3.initwith(this)
//        startKoin {
//            androidLogger()
//            androidContext(this@UnsplashApplication3)
//            modules(
//                listOf(
//                    share,
//                    bindModule,
//                    network,
//                    repositoryModule,
//                    viewmodelModule
//
//                )
//            )
//        }
//    }
//}