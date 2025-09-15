package com.example.myapplication.unsplash3koin.presitation3.feed3.collection3

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.unsplash3koin.data3.UnsplashApiService3
import com.example.myapplication.unsplash3koin.data3.response3.CollectionsItemsRp3

import kotlinx.coroutines.launch
import java.util.concurrent.CancellationException

class feedcollectionViewModel3(val unsplashApiService: UnsplashApiService3): ViewModel(){

    companion object{
        const val PER_PAGE = 30

        val LOGTAG = feedcollectionViewModel3::class.java.name

        fun getNextPageState(pageSize: Int): FeedCollectionUiState3.NextPageState{
            return if (pageSize < PER_PAGE){
                FeedCollectionUiState3.NextPageState.NO_MORE_ITEMS
            }else{
                FeedCollectionUiState3.NextPageState.IDLE
            }
        }
    }

    val mutableLiveData = MutableLiveData<FeedCollectionUiState3>(FeedCollectionUiState3.FirstPageLoading)
    val liveData: LiveData<FeedCollectionUiState3> get() = mutableLiveData

    init {
        loadingFirstPage()
    }

    fun loadingFirstPage() {
        viewModelScope.launch {
            try {
                mutableLiveData.value = FeedCollectionUiState3.FirstPageLoading
                val collectionn = unsplashApiService.getCollections(page = 1, perPage = PER_PAGE)
                val respond = collectionn.map { it.toUIitems() }

                mutableLiveData.value = FeedCollectionUiState3.Content(
                    item = respond,
                    currentPage = 1,
                    nextPageState = getNextPageState(pageSize = respond.size)
                )
            }catch (e : CancellationException){
                throw e
            }catch (e: Exception){
                mutableLiveData.value = FeedCollectionUiState3.FirstPageError
            }
        }
    }

    fun loadNextPageState(){
        when(val currentState = mutableLiveData.value!!){
            FeedCollectionUiState3.FirstPageLoading,
            FeedCollectionUiState3.FirstPageError,
            ->return

            is FeedCollectionUiState3.Content -> {
                when(currentState.nextPageState){
                    FeedCollectionUiState3.NextPageState.LOADING ->return
                    FeedCollectionUiState3.NextPageState.NO_MORE_ITEMS ->return
                    FeedCollectionUiState3.NextPageState.ERROR -> return
                    FeedCollectionUiState3.NextPageState.IDLE ->
                        loadNextPageInternal(currentState)
                }
            }
            else -> error("error")
        }
    }

    private fun loadNextPageInternal(currentState: FeedCollectionUiState3.Content) {
        viewModelScope.launch {
            try {
                mutableLiveData.value = currentState.copy(
                    nextPageState = FeedCollectionUiState3.NextPageState.LOADING
                )
                val nextPage = currentState.currentPage + 1
                val collection = unsplashApiService.getCollections(page = nextPage, perPage = PER_PAGE)
                val respon = collection.map { it.toUIitems() }

                mutableLiveData.value = currentState.copy(
                    item = (currentState.item + respon).distinctBy { it.id },
                    currentPage = nextPage,
                    nextPageState = getNextPageState(pageSize = respon.size)
                )
            }catch (e : CancellationException){
                throw e
            }catch (e: Exception){
                mutableLiveData.value = currentState.copy(
                    nextPageState = FeedCollectionUiState3.NextPageState.ERROR
                )
            }
        }
    }

    private fun CollectionsItemsRp3.toUIitems(): FeedCollectionUiState3.CollectionsItem{
        return FeedCollectionUiState3.CollectionsItem(
            id = id,
            title = title,
            description = description?:"no des",
            photocover = coverPhoto.urls.regular
        )
    }


}