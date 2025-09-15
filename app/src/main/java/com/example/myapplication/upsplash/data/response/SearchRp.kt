package com.example.myapplication.upsplash.data.response

import com.squareup.moshi.Json

data class SearchRp(
    @Json(name = "total") val name: Int,
    @Json(name= "total_pages") val totalPages:Int,
    @Json(name = "results") val result:List<CollectionsItemRp.CoverPhoto>
)

