package com.example.myapplication.unsplash3koin.data3.response3


import com.squareup.moshi.Json

data class SearchRp3(
    @Json(name = "total") val name: Int,
    @Json(name= "total_pages") val totalPages:Int,
    @Json(name = "results") val result:List<CollectionsItemRp3.CoverPhoto>
)