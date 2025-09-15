package com.example.myapplication.unsplash3koin.presitation3.feed3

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
import com.example.myapplication.databinding.FragmentFeeds3Binding
import com.example.myapplication.unsplash3koin.presitation3.feed3.collection3.FeedCollectionFragment3
import com.example.myapplication.unsplash3koin.presitation3.feed3.photo3.FeedPhotoFragment3
import com.example.myapplication.unsplash3koin.presitation3.search3.SearchhFragment3

import com.google.android.material.tabs.TabLayoutMediator

class FeedsFragment3 : BaseFragment1WithViewBinding<FragmentFeeds3Binding>(
    inflateViewBinding = FragmentFeeds3Binding::inflate,
){
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.searchButton.setOnClickListener {
            parentFragmentManager.commit {
                setReorderingAllowed(true)
                addToBackStack(null)
                replace<SearchhFragment3>(
                    containerViewId = R.id.container,
                    tag = SearchhFragment3::class.java.name
                )
            }
        }
        setupViewPager()
    }

    private fun setupViewPager() {
        binding.viewPager.run {
            adapter = viewPagerAdapter(this@FeedsFragment3)

            TabLayoutMediator(
                binding.tabsLayout,
                this
            ){tab,position ->
                tab.text = when(position){
                    0 -> "Collections"
                    1 -> "Photos"
                    else -> error("error $position")
                }

            }.attach()
        }
    }
}

class viewPagerAdapter(fragment: Fragment): FragmentStateAdapter(fragment){
    override fun getItemCount(): Int {
        return 2
    }

    override fun createFragment(position: Int): Fragment {
        return  when(position){
            0 -> FeedCollectionFragment3.newInstance()
            1 -> FeedPhotoFragment3.newInstance()
            else -> error("error $position")
        }
    }

}