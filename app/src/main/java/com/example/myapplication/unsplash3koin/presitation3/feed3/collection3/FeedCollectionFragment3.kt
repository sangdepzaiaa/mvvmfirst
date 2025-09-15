package com.example.myapplication.unsplash3koin.presitation3.feed3.collection3

import android.content.Intent
import android.os.Bundle

import android.view.View
import android.view.ViewGroup
import androidx.core.view.isGone
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapplication.Fragments.BaseFragment1WithViewBinding
import com.example.myapplication.Fragments.DemoFragment
import com.example.myapplication.R
import com.example.myapplication.databinding.FragmentFeedCollection3Binding
import com.example.myapplication.unsplash3koin.UnsplashServiceLocator3


class FeedCollectionFragment3: BaseFragment1WithViewBinding<FragmentFeedCollection3Binding>(
    inflateViewBinding = FragmentFeedCollection3Binding::inflate,
){
    private val vm by viewModels<feedcollectionViewModel3>(
        factoryProducer = {
            viewModelFactory {
                addInitializer(feedcollectionViewModel3::class){
                    feedcollectionViewModel3(unsplashApiService = UnsplashServiceLocator3.unsplashApiService)
                }
            }
        }
    )

    private val feedCollectionItemAdapter3 by lazy {
        FeedCollectionItemAdapter3(
            onCLick = ::onClick,
            requestManager = Glide.with(this@FeedCollectionFragment3)
        )
    }

    private fun onClick(collectionsItem: FeedCollectionUiState3.CollectionsItem) {
        startActivity(Intent(requireContext(), DemoFragment::class.java))
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupView()
        bindviewmodel()
    }

    override fun onDestroyView() {
        binding.recyclerView.adapter = null // avoid memory leaks
        super.onDestroyView()
    }


    private fun setupView() {
        binding.recyclerView.run {
            setHasFixedSize(true)
            layoutManager = LinearLayoutManager(context)
            adapter = feedCollectionItemAdapter3
        }
    }

    private fun bindviewmodel() {
        vm.liveData.observe(viewLifecycleOwner,::render)
        val linearLayoutManager = binding.recyclerView.layoutManager as LinearLayoutManager

        binding.recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener(){
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                if (dy > 0 && linearLayoutManager.findLastVisibleItemPosition()
                    + 3 >= linearLayoutManager.itemCount){
                    vm.loadNextPageState()
                }
            }
        }
        )

    }

    private fun render(feedCollectionUiState: FeedCollectionUiState3?) {
        when(feedCollectionUiState){
            FeedCollectionUiState3.FirstPageLoading ->{
                binding.progressBar.isVisible = true
                binding.textError.isGone = true
                feedCollectionItemAdapter3.submitList(emptyList())
            }
            FeedCollectionUiState3.FirstPageError ->{
                binding.progressBar.isGone = true
                binding.textError.isVisible = true
                binding.textError.text = "Đã lỗi, hãy thử lại"
                feedCollectionItemAdapter3.submitList(emptyList())
            }
            is FeedCollectionUiState3.Content ->{
                binding.textError.isGone = true
                binding.progressBar.isGone = true
                feedCollectionItemAdapter3.submitList(feedCollectionUiState.item)
            }
            else -> ("error")
        }
    }
    companion object{
        fun newInstance() = FeedCollectionFragment3()
    }
}