package com.example.myapplication.unsplash2.presitation2.feed2.photo2

import android.os.Bundle
import android.view.View
import com.example.myapplication.Fragments.BaseFragment1WithViewBinding
import com.example.myapplication.databinding.FragmentFeedPhoto2Binding
import com.example.myapplication.databinding.FragmentFeeds2Binding
import dagger.hilt.android.AndroidEntryPoint


class FeedPhotoFragment2:BaseFragment1WithViewBinding<FragmentFeedPhoto2Binding>(
    inflateViewBinding = FragmentFeedPhoto2Binding::inflate,
){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }
    companion object{
        fun newInstance() = FeedPhotoFragment2()
    }
}