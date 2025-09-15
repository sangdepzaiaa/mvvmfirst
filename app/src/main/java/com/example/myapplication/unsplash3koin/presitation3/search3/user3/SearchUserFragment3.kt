package com.example.myapplication.unsplash3koin.presitation3.search3.user3

import android.os.Bundle
import android.view.View
import com.example.myapplication.Fragments.BaseFragment1WithViewBinding
import com.example.myapplication.databinding.FragmentSearchUser3Binding


class SearchUserFragment3 : BaseFragment1WithViewBinding<FragmentSearchUser3Binding>(
    inflateViewBinding = FragmentSearchUser3Binding::inflate,
) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }

    companion object{
        fun instance() = SearchUserFragment3()
    }

}