package com.example.myapplication.demo_navigation

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.myapplication.Fragments.BaseFragment1WithViewBinding
import com.example.myapplication.R
import com.example.myapplication.databinding.FragmentSecond4Binding


class FourthFragment4: BaseFragment1WithViewBinding<FragmentSecond4Binding>(
    inflateViewBinding = FragmentSecond4Binding::inflate,
)  {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }

}