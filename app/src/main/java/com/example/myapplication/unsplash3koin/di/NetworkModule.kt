package com.example.myapplication.unsplash3koin.di

import com.example.myapplication.BuildConfig
import com.example.myapplication.unsplash3koin.UnsplashServiceLocator3
import com.example.myapplication.unsplash3koin.UnsplashServiceLocator3.BASE_URL
import com.example.myapplication.unsplash3koin.data3.UnsplashApiService3
import com.example.myapplication.unsplash3koin.data3.intercepter3.AuthorizationInterceptor3
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.core.qualifier.named
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory
import retrofit2.converter.moshi.MoshiConverterFactory

val network = module {
    factory(named("cliendid")) { provideclientid() }
    factory(named("baseurl")) { providebaseurl() }
    single { AuthorizationInterceptor3(get(qualifier = named(name = "cliendid"))) }
    single { provideMoshi() }
    single { okHttpClient(get(),get()) }
    single { provodehttpLoggingInterceptor() }
    single { provideMoshiConverterFactory(get()) }
    single { provideRxjava3() }
    single { provideRetrofit<UnsplashApiService3>(get(),get(),get(),get(qualifier = named("baseurl"))) }
}

private fun providebaseurl() = BASE_URL
private fun provideclientid() = BuildConfig.UNSPLASH_CLIENT_ID

private fun provideMoshi() =
    Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()


private fun provodehttpLoggingInterceptor() =
    HttpLoggingInterceptor().apply {
        level = if(BuildConfig.DEBUG){
            HttpLoggingInterceptor.Level.BODY
        }else{
            HttpLoggingInterceptor.Level.NONE
        }
    }


private fun okHttpClient(
    httpLoggingInterceptor: HttpLoggingInterceptor,
    authorizationInterceptor3: AuthorizationInterceptor3
) =
    OkHttpClient.Builder()
        .connectTimeout(30,java.util.concurrent.TimeUnit.SECONDS)
        .readTimeout(30,java.util.concurrent.TimeUnit.SECONDS)
        .writeTimeout(30,java.util.concurrent.TimeUnit.SECONDS)
        .addNetworkInterceptor(httpLoggingInterceptor)
        .addInterceptor(authorizationInterceptor3)
        .build()

private fun provideMoshiConverterFactory(moshi: Moshi) = MoshiConverterFactory.create()

private fun provideRxjava3() = RxJava3CallAdapterFactory.create()

private inline fun <reified T> provideRetrofit(
    okHttpClient: OkHttpClient,
    moshiConverterFactory:MoshiConverterFactory,
    rxJava3CallAdapterFactory: RxJava3CallAdapterFactory,
    baseUrl:String
) =
    Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(moshiConverterFactory)
        .addCallAdapterFactory(rxJava3CallAdapterFactory)
        .client(okHttpClient)
        .build()
        .create(T::class.java)


