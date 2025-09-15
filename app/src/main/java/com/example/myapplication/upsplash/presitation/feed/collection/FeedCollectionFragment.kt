package com.example.myapplication.upsplash.presitation.feed.collection

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.view.isGone
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapplication.Fragments.BaseFragment1WithViewBinding
import com.example.myapplication.Fragments.DemoFragment
import com.example.myapplication.databinding.FragmentFeedCollectionBinding
import com.example.myapplication.upsplash.UnsplashServiceLocator
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class FeedCollectionFragment:BaseFragment1WithViewBinding<FragmentFeedCollectionBinding>(
    inflateViewBinding = FragmentFeedCollectionBinding::inflate,
){
    private val vm by viewModels<feedcollectionViewModel>(
//        factoryProducer = {
//            viewModelFactory {
//                addInitializer(feedcollectionViewModel::class){
//                    feedcollectionViewModel(unsplashApiService = UnsplashServiceLocator.unsplashApiService)
//                }
//            }
//        }
    )

    private val feedCollectionItemAdapter by lazy {
        FeedCollectionItemAdapter(
            onCLick = ::onClick,
            requestManager = Glide.with(this@FeedCollectionFragment)
        )
    }

    private fun onClick(collectionsItem: FeedCollectionUiState.CollectionsItem) {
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
            adapter = feedCollectionItemAdapter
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

    private fun render(feedCollectionUiState: FeedCollectionUiState?) {
        when(feedCollectionUiState){
            FeedCollectionUiState.FirstPageLoading ->{
                binding.progressBar.isVisible = true
                binding.textError.isGone = true
                feedCollectionItemAdapter.submitList(emptyList())
            }
            FeedCollectionUiState.FirstPageError ->{
                binding.progressBar.isGone = true
                binding.textError.isVisible = true
                binding.textError.text = "Đã lỗi, hãy thử lại"
                feedCollectionItemAdapter.submitList(emptyList())
            }
            is FeedCollectionUiState.Content ->{
                binding.textError.isGone = true
                binding.progressBar.isGone = true
                feedCollectionItemAdapter.submitList(feedCollectionUiState.item)
            }
            else -> ("error")
        }
    }
    companion object{
        fun newInstance() = FeedCollectionFragment()
    }
}


