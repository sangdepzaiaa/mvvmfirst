package com.example.myapplication.unsplash2.presitation2.search2.photo2

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.myapplication.Fragments.BaseFragment1WithViewBinding
import com.example.myapplication.Fragments.DemoFragment
import com.example.myapplication.databinding.FragmentSearchPhoto2Binding
import com.example.myapplication.unsplash2.UnsplashServiceLocator2
import com.example.myapplication.unsplash2.presitation2.feed2.collection2.FeedCollectionItemAdapter2
import com.example.myapplication.unsplash2.presitation2.feed2.collection2.FeedCollectionUiState2
import com.example.myapplication.unsplash2.presitation2.search2.SearchViewModel2
import dagger.hilt.android.AndroidEntryPoint


class SearchPhotoFragment2:BaseFragment1WithViewBinding<FragmentSearchPhoto2Binding>(
    inflateViewBinding = FragmentSearchPhoto2Binding::inflate,
){
    val vm by activityViewModels<SearchViewModel2>(
        factoryProducer = {
            viewModelFactory {
                addInitializer(SearchViewModel2::class){
                    SearchViewModel2(unsplashApiService2 = UnsplashServiceLocator2.unsplashApiService2)
                }
            }
        }
    )

   private val feedCollectionItemAdapter2 by lazy {
        FeedCollectionItemAdapter2(
            onclick = ::onClick,
            requestManager = Glide.with(this@SearchPhotoFragment2)
        )
    }

    private fun onClick(collectionItems: FeedCollectionUiState2.CollectionItems) {
        startActivity(Intent(requireContext(),DemoFragment::class.java))
    }



    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupView()
        bindVM()
    }

    private fun setupView() {
        binding.recyclerview.run {
            setHasFixedSize(true)
            layoutManager = LinearLayoutManager(context)
            adapter = feedCollectionItemAdapter2
        }
    }

    private fun bindVM() {
        vm.liveDataResult.observe(viewLifecycleOwner,
            feedCollectionItemAdapter2::submitList)
    }

    companion object{
        fun newInstance() = SearchPhotoFragment2()
    }

}