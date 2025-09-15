package com.example.myapplication.unsplash2.data2.response2


import com.squareup.moshi.Json

data class SearchRp2(
    @Json(name = "total") val total: Int,
    @Json(name = "total_pages") val totalpages:Int,
    @Json(name = "results") val result: List<CollectionsItemsRp2>
)