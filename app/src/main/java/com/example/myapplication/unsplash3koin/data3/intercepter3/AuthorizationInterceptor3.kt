package com.example.myapplication.unsplash3koin.data3.intercepter3

import okhttp3.Interceptor
import okhttp3.Response

class AuthorizationInterceptor3(val clientId: String): Interceptor {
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