package com.example.myapplication.unsplash2.data2

import com.example.myapplication.unsplash2.data2.response2.CollectionsItemRp2
import com.example.myapplication.unsplash2.data2.response2.CollectionsItemsRp2
import com.example.myapplication.unsplash2.data2.response2.SearchRp2
import com.example.myapplication.unsplash3koin.data3.UnsplashApiService3
import com.squareup.moshi.Json
import retrofit2.Retrofit
import retrofit2.create
import retrofit2.http.GET
import retrofit2.http.Query


interface UnsplashApiService2{

    @GET("collections")
    suspend fun getCollections(
        @Query("page")  page:Int,
        @Query("per_page") perPage:Int
    ):List<CollectionsItemRp2>

    @GET("search/photos")
    suspend fun getSearch(
        @Query("query") query: String,
        @Query("page") page: Int,
        @Query("per_page") perPage: Int,
    ):SearchRp2

    companion object{
        operator fun invoke(retrofit: Retrofit):UnsplashApiService2 = retrofit.create()
    }
}