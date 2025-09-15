package com.example.myapplication.upsplash

import com.example.myapplication.BuildConfig
import com.example.myapplication.upsplash.data.UnsplashApiService
import com.example.myapplication.upsplash.data.intercepter.AuthorizationInterceptor
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Qualifier
import javax.inject.Singleton
const val BASE_URL = "https://api.unsplash.com/"

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class annotationbaseurl

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class annotationapikeyclient


@Suppress("unused")
@Module
@InstallIn(SingletonComponent::class)
internal interface UnsplashServiceLocator{



//    var unsplashApplication:UnsplashApplication?=null
//
//    @MainThread
//    fun initwith(app: UnsplashApplication){
//        unsplashApplication = app
//    }
//
//    @get:MainThread
//    val application:UnsplashApplication
//        get() = checkNotNull(unsplashApplication){
//            "OK"
//        }



    companion object{
        @Provides
        @annotationbaseurl
        fun annotationbaseurl():String = BASE_URL

        @Provides
        @annotationapikeyclient
        fun annotationapikeyclient():String = BuildConfig.UNSPLASH_CLIENT_ID

        @Provides
        @Singleton
        fun moshi():Moshi = Moshi.Builder()
            .addLast(KotlinJsonAdapterFactory())
            .build()

       @Provides
       fun httpLoggingInterceptor():HttpLoggingInterceptor = HttpLoggingInterceptor().apply {
           level = if (BuildConfig.DEBUG){
               HttpLoggingInterceptor.Level.BODY
           }else{
               HttpLoggingInterceptor.Level.NONE
           }
       }

//        @Provides
//        fun authorizationInterceptor():AuthorizationInterceptor =
//            AuthorizationInterceptor(clientId = BuildConfig.UNSPLASH_CLIENT_ID)


        @Provides
        @Singleton
        fun prookhttp(
            httpLoggingInterceptor: HttpLoggingInterceptor,
            authorizationInterceptor: AuthorizationInterceptor
        ): OkHttpClient = OkHttpClient.Builder()
            .connectTimeout(30,java.util.concurrent.TimeUnit.SECONDS)
            .readTimeout(30,java.util.concurrent.TimeUnit.SECONDS)
            .writeTimeout(30,java.util.concurrent.TimeUnit.SECONDS)
            .addNetworkInterceptor(httpLoggingInterceptor)
            .addInterceptor(authorizationInterceptor)
            .build()


        @Provides
        @Singleton
        fun proretrofit(
            okHttpClient: OkHttpClient,
            moshi: Moshi,
            @annotationbaseurl baseurl: String
        ): Retrofit = Retrofit.Builder()
            .baseUrl(baseurl)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .client(okHttpClient)
            .build()

        @Singleton
        @Provides
        fun unsplashapi(retrofit: Retrofit):UnsplashApiService = UnsplashApiService.invoke(retrofit)

    }
}