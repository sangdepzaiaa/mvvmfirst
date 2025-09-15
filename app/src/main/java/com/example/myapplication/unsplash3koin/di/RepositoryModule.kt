package com.example.myapplication.unsplash3koin.di

import com.example.myapplication.unsplash3koin.data3.UnsplashApiService3
import com.example.myapplication.unsplash3koin.data3.response3.SearchRp3
import io.reactivex.rxjava3.core.Single
import org.koin.dsl.module

val repositoryModule = module {
    single<SearchReposotory> { SearchReposotoryIMP(get()) }
}

interface SearchReposotory{
    suspend fun searchPhotos(query:String,page:Int,perPage:Int): SearchRp3
    fun searchphotoRx(query:String,page:Int,perPage:Int): Single<SearchRp3>
}

class SearchReposotoryIMP(
    private val searchapi: UnsplashApiService3
):SearchReposotory{
    override suspend fun searchPhotos(query: String, page: Int, perPage: Int): SearchRp3 {
        return searchapi.searchPhotos(query, page, perPage)
    }

    override fun searchphotoRx(query: String, page: Int, perPage: Int): Single<SearchRp3> {
        return searchapi.searchphotoRx(query, page, perPage)
    }

}