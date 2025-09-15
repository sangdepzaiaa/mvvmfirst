package com.example.myapplication.unsplash2.presitation2.feed2.collection2




sealed interface FeedCollectionUiState2{
    data object FirstPageLoading:FeedCollectionUiState2
    data object FirstPageError:FeedCollectionUiState2

    data class Content(
        val item: List<CollectionItems>,
        val currentPage:Int,
        val nextPageState: NextPageState
    ):FeedCollectionUiState2

    data class CollectionItems(
        val id:String,
        val title: String,
        val description:String,
        val photocover:String
    ):FeedCollectionUiState2

    enum class NextPageState{
        LOADING,
        ERROR,
        NO_MORE_ITEMS,
        IDLE
    }



}