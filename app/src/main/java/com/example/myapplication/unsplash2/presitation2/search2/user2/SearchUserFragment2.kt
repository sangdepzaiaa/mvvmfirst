package com.example.myapplication.unsplash2.presitation2.search2.user2

import android.os.Bundle
import android.view.View
import com.example.myapplication.Fragments.BaseFragment1WithViewBinding
import com.example.myapplication.databinding.FragmentSearchUser2Binding
import dagger.hilt.android.AndroidEntryPoint


class SearchUserFragment2 : BaseFragment1WithViewBinding<FragmentSearchUser2Binding>(
    inflateViewBinding = FragmentSearchUser2Binding::inflate,
){
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }
    companion object{
        fun newInstance() = SearchUserFragment2()
    }
}