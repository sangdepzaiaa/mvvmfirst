package com.example.myapplication.demo_navigation

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.navigation.fragment.findNavController
import com.example.myapplication.Fragments.BaseFragment1WithViewBinding
import com.example.myapplication.R
import com.example.myapplication.databinding.FragmentFirst4Binding

class FirstFragment4 : BaseFragment1WithViewBinding<FragmentFirst4Binding>(
    inflateViewBinding = FragmentFirst4Binding::inflate
) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btn.setOnClickListener {
            findNavController().navigate(
                resId = R.id.action_firstFragment4_to_secondFragment4,
                args = bundleOf("FirstFragment4" to "Android007")
            )
        }
        binding.btn2.setOnClickListener {
            findNavController().navigate(
                resId = R.id.action_firstFragment4_to_secondgraph,
                args = bundleOf("FirstFragment4" to "Android007")
            )
        }
    }

}