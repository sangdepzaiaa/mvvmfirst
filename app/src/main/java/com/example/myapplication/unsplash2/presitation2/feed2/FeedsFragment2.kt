package com.example.myapplication.unsplash2.presitation2.feed2

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.commit
import androidx.fragment.app.replace
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.myapplication.Fragments.BaseFragment1WithViewBinding
import com.example.myapplication.R
import com.example.myapplication.databinding.FragmentFeeds2Binding
import com.example.myapplication.unsplash2.presitation2.feed2.collection2.FeedCollectionFragment2
import com.example.myapplication.unsplash2.presitation2.feed2.photo2.FeedPhotoFragment2
import com.example.myapplication.unsplash2.presitation2.search2.SearchhFragment2
import com.google.android.material.tabs.TabLayoutMediator
import dagger.hilt.android.AndroidEntryPoint


class FeedsFragment2 :BaseFragment1WithViewBinding<FragmentFeeds2Binding>(
    inflateViewBinding = FragmentFeeds2Binding::inflate,
){
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.searchButton.setOnClickListener {
            parentFragmentManager.commit {
                setReorderingAllowed(true)
                replace<SearchhFragment2>(
                    containerViewId = R.id.container,
                    tag = SearchhFragment2::class.simpleName
                )
            }
        }
        setupAdapter()
    }
    fun setupAdapter(){
        binding.viewPager.run {
           adapter =  viewpagerAdapter(this@FeedsFragment2)

            TabLayoutMediator(
                binding.tabsLayout,
                this
            ){tab,pos ->
                tab.text = when(pos){
                    0 -> "Collections"
                    1 ->  "Photos"
                    else -> error("$pos")
                }

            }.attach()
        }
    }
}

class viewpagerAdapter(fragment: Fragment): FragmentStateAdapter(fragment){
    override fun getItemCount(): Int {
        return 2
    }

    override fun createFragment(position: Int): Fragment {
        return when(position){
            0 -> FeedCollectionFragment2.newInstance()
            1 -> FeedPhotoFragment2.newInstance()
            else -> error("$position")
        }
    }

}