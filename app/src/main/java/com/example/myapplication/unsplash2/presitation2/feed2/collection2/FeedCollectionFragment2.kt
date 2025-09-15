package com.example.myapplication.unsplash2.presitation2.feed2.collection2

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.view.isGone
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.LayoutManager
import com.bumptech.glide.Glide
import com.example.myapplication.Fragments.BaseFragment1WithViewBinding
import com.example.myapplication.Fragments.DemoFragment
import com.example.myapplication.databinding.FragmentFeedCollection2Binding
import com.example.myapplication.unsplash2.UnsplashServiceLocator2
import com.example.myapplication.upsplash.presitation.feed.collection.FeedCollectionUiState


class FeedCollectionFragment2:BaseFragment1WithViewBinding<FragmentFeedCollection2Binding>(
    inflateViewBinding = FragmentFeedCollection2Binding::inflate
){
    val vm by viewModels<feedcollectionViewModel2>(
        factoryProducer = {
            viewModelFactory {
                addInitializer(feedcollectionViewModel2::class){
                    feedcollectionViewModel2(unsplashApiService2 = UnsplashServiceLocator2.unsplashApiService2)
                }
            }
        }
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bindvm()
        setupview()
    }


    val feedCollectionItemAdapter2 by lazy {
        FeedCollectionItemAdapter2(
            onclick = ::onClick,
            requestManager = Glide.with(requireContext())
        )
    }

    private fun onClick(collectionItems: FeedCollectionUiState2.CollectionItems) {
           startActivity(Intent(requireContext(),DemoFragment::class.java))
    }

    private fun setupview() {
        binding.recyclerView.run {
            setHasFixedSize(true)
            layoutManager = LinearLayoutManager(context)
            adapter = feedCollectionItemAdapter2
        }
    }

    private fun bindvm() {
        fun render(feedCollectionUiState2: FeedCollectionUiState2?) {
            when(feedCollectionUiState2){
                FeedCollectionUiState2.FirstPageLoading -> {
                    binding.progressBar.isVisible = true
                    binding.textError.isGone = true
                    feedCollectionItemAdapter2.submitList(emptyList())
                }
                FeedCollectionUiState2.FirstPageError -> {
                    binding.progressBar.isGone = true
                    binding.textError.isVisible = true
                    binding.textError.text = "vui longf thu laij"
                    feedCollectionItemAdapter2.submitList(emptyList())
                }
                is FeedCollectionUiState2.Content -> {
                    binding.progressBar.isGone = true
                    binding.textError.isGone = true
                    feedCollectionItemAdapter2.submitList(feedCollectionUiState2.item)
                }
                else -> error("error")
            }
        }
        vm.liveData.observe(viewLifecycleOwner,::render)
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val linearLayoutManager = binding.recyclerView.layoutManager as LinearLayoutManager

        binding.recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener(){
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                if (dy > 0 && linearLayoutManager.findLastVisibleItemPosition() + 3
                    < linearLayoutManager.itemCount){
                    vm.loadnextpage()
                }
            }
        })

    }
    companion object{
        fun newInstance() = FeedCollectionFragment2()
    }


}
