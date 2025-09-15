package com.example.myapplication.unsplash3koin

import androidx.annotation.MainThread
import com.example.myapplication.BuildConfig
import com.example.myapplication.unsplash3koin.data3.UnsplashApiService3
import com.example.myapplication.unsplash3koin.data3.intercepter3.AuthorizationInterceptor3

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object UnsplashServiceLocator3 {
    const val BASE_URL = "https://api.unsplash.com/"

//    var unsplashApplication: UnsplashApplication3?=null
//
//    @MainThread
//    fun initwith(app: UnsplashApplication3){
//        unsplashApplication = app
//    }
//
//    @get:MainThread
//    val application: UnsplashApplication3
//        get() = checkNotNull(unsplashApplication){
//            "OK"
//        }

    val moshi: Moshi by lazy {
        Moshi.Builder()
            .addLast(KotlinJsonAdapterFactory())
            .build()
    }

    val httpLoggingInterceptor by lazy {
        HttpLoggingInterceptor().apply {
            level = if(BuildConfig.DEBUG){
                HttpLoggingInterceptor.Level.BODY
            }else{
                HttpLoggingInterceptor.Level.NONE
            }
        }
    }

    val authorizationInterceptor3: AuthorizationInterceptor3
        get() = AuthorizationInterceptor3(clientId = BuildConfig.UNSPLASH_CLIENT_ID)

    val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(30,java.util.concurrent.TimeUnit.SECONDS)
            .readTimeout(30,java.util.concurrent.TimeUnit.SECONDS)
            .writeTimeout(30,java.util.concurrent.TimeUnit.SECONDS)
            .addNetworkInterceptor(httpLoggingInterceptor)
            .addInterceptor(authorizationInterceptor3)
            .build()
    }

    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .client(okHttpClient)
            .build()
    }

    val unsplashApiService: UnsplashApiService3 by lazy { UnsplashApiService3.invoke(retrofit) }
}