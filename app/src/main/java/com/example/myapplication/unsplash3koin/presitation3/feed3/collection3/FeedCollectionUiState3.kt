package com.example.myapplication.unsplash3koin.presitation3.feed3.collection3

interface FeedCollectionUiState3 {
    data object FirstPageLoading: FeedCollectionUiState3
    data object FirstPageError: FeedCollectionUiState3
    data class Content(
        val item: List<CollectionsItem>,
        val currentPage: Int,
        val nextPageState:NextPageState
    ): FeedCollectionUiState3

    data class CollectionsItem(
        val id:String,
        val title: String,
        val description:String,
        val photocover:String
    ): FeedCollectionUiState3


    enum class NextPageState {
        LOADING,
        ERROR,
        NO_MORE_ITEMS,
        IDLE
    }
}