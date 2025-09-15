package com.example.myapplication.unsplash2.presitation2.search2

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.bumptech.glide.Glide
import com.example.myapplication.Fragments.BaseFragment1WithViewBinding
import com.example.myapplication.Fragments.DemoFragment
import com.example.myapplication.databinding.FragmentSearchh2Binding
import com.example.myapplication.unsplash2.UnsplashServiceLocator2
import com.example.myapplication.unsplash2.presitation2.feed2.collection2.FeedCollectionItemAdapter2
import com.example.myapplication.unsplash2.presitation2.feed2.collection2.FeedCollectionUiState2
import com.example.myapplication.unsplash2.presitation2.search2.photo2.SearchPhotoFragment2
import com.example.myapplication.unsplash2.presitation2.search2.user2.SearchUserFragment2
import com.google.android.material.tabs.TabLayoutMediator


class SearchhFragment2:BaseFragment1WithViewBinding<FragmentSearchh2Binding>(
    inflateViewBinding = FragmentSearchh2Binding::inflate,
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

    val feedCollectionItemAdapter2 by lazy {
        FeedCollectionItemAdapter2(
            onclick = ::onClick,
            requestManager = Glide.with(requireContext())
        )
    }

    fun onClick(collectionItems: FeedCollectionUiState2.CollectionItems) {
        startActivity(Intent(requireContext(),DemoFragment::class.java))
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupview()
    }

    private fun setupview() {
        binding.viewpager.run {
            adapter = viewpagerAdapter(this@SearchhFragment2)
            TabLayoutMediator(
                binding.tablayout,
                this
            ){tab,pos -> {
                tab.text = when(pos){
                    0 -> "Collections"
                    1 -> "Photos"
                    else -> error("error")
                }
            }
            }.attach()
        }
        binding.searchEditText.addTextChangedListener(object : TextWatcher{
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun afterTextChanged(p0: Editable?) {
                   vm.getResult(p0.toString())
            }

        })
        binding.toolbar.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

}

class viewpagerAdapter(fragment: Fragment):FragmentStateAdapter(fragment){
    override fun getItemCount(): Int {
        return 2
    }

    override fun createFragment(position: Int): Fragment {
        return when(position){
            0 -> SearchPhotoFragment2.newInstance()
            1 -> SearchUserFragment2.newInstance()
            else -> error("error")
        }
    }
}


