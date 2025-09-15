package com.example.myapplication.unsplash3koin.presitation3.feed3.photo3

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.myapplication.Fragments.BaseFragment1WithViewBinding
import com.example.myapplication.R
import com.example.myapplication.databinding.FragmentFeedPhoto3Binding


class FeedPhotoFragment3 : BaseFragment1WithViewBinding<FragmentFeedPhoto3Binding>(
    inflateViewBinding = FragmentFeedPhoto3Binding::inflate,
){

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    }


    companion object{
        fun newInstance() = FeedPhotoFragment3()
    }

}