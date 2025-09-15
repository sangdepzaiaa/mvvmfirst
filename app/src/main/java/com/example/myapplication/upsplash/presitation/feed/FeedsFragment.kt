package com.example.myapplication.upsplash.presitation.feed

import android.os.Bundle
import android.view.View
import androidx.fragment.app.replace
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.myapplication.Fragments.BaseFragment1WithViewBinding
import com.example.myapplication.R
import com.example.myapplication.databinding.FragmentFeedsBinding
import com.example.myapplication.upsplash.presitation.feed.collection.FeedCollectionFragment
import com.example.myapplication.upsplash.presitation.feed.photo.FeedPhotoFragment
import com.example.myapplication.upsplash.presitation.search.SearchhFragment
import com.google.android.material.tabs.TabLayoutMediator
import androidx.fragment.app.add
import com.example.myapplication.upsplash.ShareBitweenFragmentinActivity
import com.example.myapplication.upsplash.UserRepository
import com.google.android.material.tabs.TabLayout.ViewPagerOnTabSelectedListener
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class FeedsFragment :BaseFragment1WithViewBinding<FragmentFeedsBinding>(
    inflateViewBinding = FragmentFeedsBinding::inflate,
){
    @Inject
    internal lateinit var userRepository: UserRepository

    @Inject
    internal  lateinit var shareBitweenFragmentinActivity: ShareBitweenFragmentinActivity
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.searchButton.setOnClickListener {
            parentFragmentManager.commit {
                setReorderingAllowed(true)
                addToBackStack(null)
                replace<SearchhFragment>(
                    containerViewId = R.id.container,
                    tag = SearchhFragment::class.java.name
                )
            }
        }
        setupViewPager()
        println(">>> Fragment userRepository $userRepository")
        shareBitweenFragmentinActivity.doSomething()
    }

    private fun setupViewPager() {
        binding.viewPager.run {
            adapter = viewPagerAdapter(this@FeedsFragment)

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

private class viewPagerAdapter(fragment: Fragment):FragmentStateAdapter(fragment){
    override fun getItemCount(): Int {
        return 2
    }

    override fun createFragment(position: Int): Fragment {
        return  when(position){
            0 -> FeedCollectionFragment.newInstance()
            1 -> FeedPhotoFragment.newInstance()
            else -> error("error $position")
        }
    }

}