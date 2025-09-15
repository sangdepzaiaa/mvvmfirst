package com.example.myapplication.unsplash3koin.presitation3.search3

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.distinctUntilChanged
import androidx.lifecycle.liveData
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import com.example.myapplication.unsplash3koin.data3.UnsplashApiService3
import com.example.myapplication.unsplash3koin.di.SearchReposotory
import com.example.myapplication.unsplash3koin.presitation3.debounce3
import com.example.myapplication.unsplash3koin.presitation3.feed3.collection3.FeedCollectionUiState3

import kotlinx.coroutines.Dispatchers

class SearchViewModel3(val searchReposotory: SearchReposotory): ViewModel(){
    val mutableLiveData = MutableLiveData<String>()
    val liveData: LiveData<String> get() = mutableLiveData

    val liveResult: LiveData<List<FeedCollectionUiState3.CollectionsItem>> = liveData
        .debounce3(duration = 650L, coroutineScope = viewModelScope)
        .distinctUntilChanged()
        .switchMap { query ->
            liveData(context = viewModelScope.coroutineContext + Dispatchers.IO){
                try {
                    val result: List<FeedCollectionUiState3.CollectionsItem> =
                        searchReposotory.searchPhotos(query, page = 1, perPage = 10)
                            .result
                            .map {
                                    coverPhoto ->
                                FeedCollectionUiState3.CollectionsItem(
                                    id = coverPhoto.id,
                                    title = coverPhoto.description.orEmpty(),
                                    description = coverPhoto.user.name,
                                    photocover = coverPhoto.urls.regular
                                )
                            }
                    emit(result)
                }catch (e: Exception){
                    emit(emptyList())
                }
            }
        }

    fun setQuery( query: String){
        mutableLiveData.value = query
    }
}