package com.example.myapplication.unsplash3koin.presitation3.search3.photo3

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.myapplication.Fragments.BaseFragment1WithViewBinding
import com.example.myapplication.Fragments.DemoFragment
import com.example.myapplication.databinding.FragmentSearchPhoto3Binding
import com.example.myapplication.unsplash3koin.UnsplashServiceLocator3
import com.example.myapplication.unsplash3koin.presitation3.feed3.collection3.FeedCollectionItemAdapter3
import com.example.myapplication.unsplash3koin.presitation3.feed3.collection3.FeedCollectionUiState3
import com.example.myapplication.unsplash3koin.presitation3.search3.SearchViewModel3
import org.koin.androidx.viewmodel.ext.android.activityViewModel


class SearchPhotoFragment3 : BaseFragment1WithViewBinding<FragmentSearchPhoto3Binding>(
    inflateViewBinding = FragmentSearchPhoto3Binding::inflate,
) {


    private fun onClick(collectionsItem: FeedCollectionUiState3.CollectionsItem) {
       startActivity(Intent(requireContext(),DemoFragment::class.java))
    }

    private val vm by activityViewModel<SearchViewModel3>(
//        factoryProducer = {
//            viewModelFactory {
//                addInitializer(SearchViewModel3::class) {
//                    SearchViewModel3(unsplashApiService = UnsplashServiceLocator3.unsplashApiService)
//                }
//            }
//        }
    )

     val feedCollectionItemAdapter by lazy {
        FeedCollectionItemAdapter3(
            onCLick = ::onClick,
            requestManager = Glide.with(this@SearchPhotoFragment3)
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupView()
        bindViewModel()
    }


    private fun setupView() {
        binding.recyclerview.run {
            setHasFixedSize(true)
            layoutManager = LinearLayoutManager(context)
            adapter = feedCollectionItemAdapter
        }
    }

    private fun bindViewModel() {
        vm.liveResult.observe(
            viewLifecycleOwner,
            feedCollectionItemAdapter::submitList
        )
    }

    companion object {
        fun newInstance() = SearchPhotoFragment3()
    }
}