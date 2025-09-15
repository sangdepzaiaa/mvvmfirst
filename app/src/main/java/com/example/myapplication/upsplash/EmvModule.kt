package com.example.myapplication.upsplash

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Qualifier


@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class DemoApiKeyQualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class DemoBaseUrlQualifier


@Module
@InstallIn(SingletonComponent::class)
interface EmvModule {
    companion object{
        @DemoBaseUrlQualifier
        @Provides
        fun providerBaseUrl(): String = "https://api.unsplash.com/"

        @DemoApiKeyQualifier
        @Provides
        fun providerApiKry(): String = "abcd"
    }
}