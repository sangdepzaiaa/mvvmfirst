package com.example.myapplication.unsplash3koin.di

import com.example.myapplication.unsplash3koin.presitation3.search3.SearchViewModel3
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewmodelModule = module {
   viewModel{
       SearchViewModel3(get())
   }

}