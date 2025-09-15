package com.example.myapplication.unsplash3koin.data3


import com.example.myapplication.unsplash3koin.data3.response3.CollectionsItemsRp3
import com.example.myapplication.unsplash3koin.data3.response3.SearchRp3
import io.reactivex.rxjava3.core.Single
import retrofit2.Retrofit
import retrofit2.create
import retrofit2.http.GET
import retrofit2.http.Query

interface UnsplashApiService3 {
    @GET("search/photos")
    suspend fun searchPhotos(
        @Query("query") query: String,
        @Query("page") page:Int,
        @Query("per_page") perPage: Int
    ): SearchRp3

    @GET("search/photos")
     fun searchphotoRx(
        @Query("query") query: String,
        @Query("page") page:Int,
        @Query("per_page") perPage: Int
    ): Single<SearchRp3>

//    @GET("search/photos")
//    suspend fun getSearch(
//        @Query("query") query: String,
//        @Query("page") page:Int,
//        @Query("per_page") perPage: Int
//    ): SearchRp3

    @GET("collections")
    suspend fun getCollections(
        @Query("page")  page: Int,
        @Query("per_page") perPage: Int
    ): List<CollectionsItemsRp3>

    companion object{
        operator fun invoke(retrofit: Retrofit): UnsplashApiService3 = retrofit.create()
    }
}