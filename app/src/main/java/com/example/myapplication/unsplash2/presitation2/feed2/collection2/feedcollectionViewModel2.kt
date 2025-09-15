package com.example.myapplication.unsplash2.presitation2.feed2.collection2

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.unsplash2.data2.UnsplashApiService2
import com.example.myapplication.unsplash2.data2.response2.CollectionsItemRp2
import com.example.myapplication.unsplash2.data2.response2.CollectionsItemsRp2
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class feedcollectionViewModel2(val unsplashApiService2: UnsplashApiService2):ViewModel(){
    companion object{
        const val PER = 30

        val tag = feedcollectionViewModel2::class.java.name

        fun getNextState(pageSize:Int): FeedCollectionUiState2.NextPageState{
            return if (pageSize < PER){
               FeedCollectionUiState2.NextPageState.NO_MORE_ITEMS
            }else{
                FeedCollectionUiState2.NextPageState.IDLE
            }
        }
    }

    val mutableLiveData = MutableLiveData<FeedCollectionUiState2>()
    val liveData:LiveData<FeedCollectionUiState2> get() = mutableLiveData

    init {
        loadingfirstpage()
    }

    fun loadingfirstpage() {
        viewModelScope.launch {
            try {
                mutableLiveData.value = FeedCollectionUiState2.FirstPageLoading

                val respond = unsplashApiService2.getCollections(page = 1, perPage = PER)
                val collectiond = respond.map { it.toUIitems() }

                mutableLiveData.value = FeedCollectionUiState2.Content(
                    item = collectiond,
                    currentPage = 1,
                    nextPageState = getNextState(pageSize = collectiond.size
                    )
                )
            }catch (e: CancellationException){
                throw e
            }catch (e: Exception){
                mutableLiveData.value = FeedCollectionUiState2.FirstPageError
            }
        }
    }

    fun loadnextpage(){
        when(val currentState = mutableLiveData.value!!){
            FeedCollectionUiState2.FirstPageLoading,
            FeedCollectionUiState2.FirstPageError,
            -> return
            is FeedCollectionUiState2.Content -> {
                when(currentState.nextPageState){
                    FeedCollectionUiState2.NextPageState.NO_MORE_ITEMS -> return
                    FeedCollectionUiState2.NextPageState.ERROR -> return
                    FeedCollectionUiState2.NextPageState.LOADING -> return
                    FeedCollectionUiState2.NextPageState.IDLE -> loadnextpageInternal(currentState)
                }
            }
            else -> error("error")
        }
    }

    private fun loadnextpageInternal(currentState: FeedCollectionUiState2.Content) {
        viewModelScope.launch {
            try {
                mutableLiveData.value = currentState.copy(
                    nextPageState = FeedCollectionUiState2.NextPageState.LOADING
                )
                val nextpage = currentState.currentPage + 1

                val respon = unsplashApiService2.getCollections(page = nextpage, perPage = PER)
                val collection = respon.map { it.toUIitems() }

                mutableLiveData.value = currentState.copy(
                    item = (currentState.item + collection).distinctBy { it.id },
                    currentPage = nextpage,
                    nextPageState = getNextState(pageSize = collection.size)
                )

            }catch (e: CancellationException){
                throw e
            }catch (e: Exception){
                mutableLiveData.value = currentState.copy(
                    nextPageState = FeedCollectionUiState2.NextPageState.ERROR
                )
            }
        }
    }


    fun CollectionsItemRp2.toUIitems() : FeedCollectionUiState2.CollectionItems{
        return FeedCollectionUiState2.CollectionItems(
            id = id,
            title = title,
            description = description?: "no des",
            photocover = coverPhoto.urls.regular
        )
    }

}

