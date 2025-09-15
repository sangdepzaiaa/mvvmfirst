package com.example.myapplication.upsplash.data.intercepter

import com.example.myapplication.gson_moshi.okhttp_demo.customHeaderInterceptor

import com.example.myapplication.upsplash.annotationapikeyclient
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Response
import javax.inject.Inject

class AuthorizationInterceptor @Inject constructor(
    @annotationapikeyclient
    val clientId: String):Interceptor{
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val newrequest = request.newBuilder()
            .addHeader(
                name = "Authorization",
                value = "Client-ID $clientId"
            )
            .build()
        val response = chain.proceed(newrequest)
        return response

    }

}