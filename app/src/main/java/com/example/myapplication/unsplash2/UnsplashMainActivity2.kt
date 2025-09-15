package com.example.myapplication.unsplash2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.fragment.app.add
import androidx.fragment.app.commit
import com.example.myapplication.R
import com.example.myapplication.databinding.ActivityUnsplashMain2Binding
import com.example.myapplication.unsplash2.presitation2.feed2.FeedsFragment2

import dagger.hilt.android.AndroidEntryPoint

class UnsplashMainActivity2 :AppCompatActivity(){
    val binding by lazy(LazyThreadSafetyMode.NONE){
        ActivityUnsplashMain2Binding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        supportFragmentManager.commit {
            setReorderingAllowed(true)
            add<FeedsFragment2>(
                containerViewId = R.id.container,
                tag = FeedsFragment2::class.java.name
            )
        }
    }
}