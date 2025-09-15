package com.example.myapplication.unsplash2.presitation2.search2

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.distinctUntilChanged
import androidx.lifecycle.liveData
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import com.example.myapplication.unsplash2.data2.UnsplashApiService2
import com.example.myapplication.unsplash2.presitation2.debounce2
import com.example.myapplication.unsplash2.presitation2.feed2.collection2.FeedCollectionUiState2
import kotlinx.coroutines.Dispatchers
import retrofit2.http.Query


class SearchViewModel2(val unsplashApiService2: UnsplashApiService2):ViewModel(){

    val mutableLiveData = MutableLiveData<String>()
    val liveData:LiveData<String> get() = mutableLiveData

    val liveDataResult:LiveData<List<FeedCollectionUiState2.CollectionItems>> = liveData
        .debounce2(duration = 700L, coroutineScope = viewModelScope)
        .distinctUntilChanged()
        .switchMap {query ->
              liveData(context =  Dispatchers.IO + viewModelScope.coroutineContext ){
                  try {
                      val  result :  List<FeedCollectionUiState2.CollectionItems> =
                          unsplashApiService2.getSearch(query , page = 1, perPage = 10).result
                              .map {cos ->
                                  FeedCollectionUiState2.CollectionItems(
                                      id = cos.id,
                                      title = cos.description.orEmpty(),
                                      description = cos.title,
                                      photocover = cos.coverPhoto.urls.regular
                                  )
                              }
                      emit(result)

                  }catch (e: Exception){
                      emit(emptyList())
                  }
                }
        }

    fun getResult(query: String){
        mutableLiveData.value = query
    }
}