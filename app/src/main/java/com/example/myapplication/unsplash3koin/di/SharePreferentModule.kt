package com.example.myapplication.unsplash3koin.di

import android.content.SharedPreferences
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val share = module {
    single {
        androidContext().getSharedPreferences("mySharepres",android.content.Context.MODE_PRIVATE)
    }
    factory {
        MySharePreferences(get())
    }
}

class MySharePreferences(private val sharePreferences: SharedPreferences){
        fun saveData(key: String,value: String){
            sharePreferences.edit().putString(key,value).apply()
        }

        fun getData(key: String):String{
            return sharePreferences.getString(key,"")?:""
        }
}