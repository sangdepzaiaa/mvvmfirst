package com.example.myapplication.unsplash3koin.di

import android.util.Log
import org.koin.core.qualifier.named
import org.koin.dsl.module
import javax.inject.Qualifier


val bindModule = module {
    single<Logger>(qualifier = named("filelogger")) { FileLogger()  }
    single<Logger>(qualifier = named("synxlogger")) { SynxLogger()  }
}

interface Logger{
    fun logger(message : String)
}

class FileLogger: com.example.myapplication.unsplash3koin.di.Logger{
    override fun logger(message: String) {
        Log.d("logger","logger: FileLogger $message")
    }
}

class SynxLogger: com.example.myapplication.unsplash3koin.di.Logger{
    override fun logger(message: String) {
        Log.d("logger","logger: SynxLogger $message")
    }
}