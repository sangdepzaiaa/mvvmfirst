package com.example.myapplication.upsplash.presitation.search

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.distinctUntilChanged
import androidx.lifecycle.liveData
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import com.example.myapplication.upsplash.data.UnsplashApiService
import com.example.myapplication.upsplash.presitation.debounce
import com.example.myapplication.upsplash.presitation.feed.collection.FeedCollectionUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import javax.inject.Inject
@HiltViewModel
class SearchViewModel @Inject constructor(val unsplashApiService: UnsplashApiService): ViewModel(){

    val mutableLiveData = MutableLiveData<String>()
    val liveData:LiveData<String> get() = mutableLiveData

    val liveResult: LiveData<List<FeedCollectionUiState.CollectionsItem>> = liveData
        .debounce(duration = 650L, coroutineScope = viewModelScope)
        .distinctUntilChanged()
        .switchMap { query ->
            liveData(context = viewModelScope.coroutineContext + Dispatchers.IO){
                try {
                    val result: List<FeedCollectionUiState.CollectionsItem> =
                        unsplashApiService.getSearch(query, page = 1, perPage = 10)
                            .result
                            .map {
                                coverPhoto ->
                                FeedCollectionUiState.CollectionsItem(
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





