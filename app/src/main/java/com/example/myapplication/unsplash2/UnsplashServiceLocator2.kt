package com.example.myapplication.unsplash2

import androidx.annotation.MainThread
import com.example.myapplication.BuildConfig
import com.example.myapplication.unsplash2.data2.UnsplashApiService2
import com.example.myapplication.unsplash2.data2.intercepter2.AuthorizationInterceptor2

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory


object UnsplashServiceLocator2{

    const val BASE_URL = "https://api.unsplash.com/"

    var unsplashApplication2: UnsplashApplication2?=null

    @MainThread
    fun withunit(app: UnsplashApplication2){
        unsplashApplication2 = app
    }

    @get:MainThread
    val unsplashApplication: UnsplashApplication2
        get() = checkNotNull(unsplashApplication2){
            "OK"
        }

    val moshi:Moshi by lazy {
        Moshi.Builder()
            .addLast(KotlinJsonAdapterFactory())
            .build()
    }

    val httpLoggingInterceptor : HttpLoggingInterceptor
        get() = HttpLoggingInterceptor().apply {
            if (BuildConfig.DEBUG){
                HttpLoggingInterceptor.Level.BODY
            }else{
                HttpLoggingInterceptor.Level.NONE
            }
        }

    val authorizationInterceptor2:AuthorizationInterceptor2
        get() = AuthorizationInterceptor2(clientId = BuildConfig.UNSPLASH_CLIENT_ID)

    val okHttpClient:OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(30L,java.util.concurrent.TimeUnit.SECONDS)
            .writeTimeout(30L,java.util.concurrent.TimeUnit.SECONDS)
            .readTimeout(30L,java.util.concurrent.TimeUnit.SECONDS)
            .addNetworkInterceptor(httpLoggingInterceptor)
            .addInterceptor(authorizationInterceptor2)
            .build()
    }

    val retrofit:Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
    }

    val unsplashApiService2:UnsplashApiService2 by lazy { UnsplashApiService2.invoke(retrofit = retrofit) }


}
