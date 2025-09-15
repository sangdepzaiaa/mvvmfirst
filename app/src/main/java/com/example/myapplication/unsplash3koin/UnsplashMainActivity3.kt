package com.example.myapplication.unsplash3koin

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.fragment.app.add
import androidx.fragment.app.commit
import com.example.myapplication.R
import com.example.myapplication.databinding.ActivityUnsplashMain3Binding
import com.example.myapplication.unsplash3koin.presitation3.feed3.FeedsFragment3
import com.example.myapplication.upsplash.presitation.feed.FeedsFragment

class UnsplashMainActivity3 : AppCompatActivity() {
    private val binding by lazy(LazyThreadSafetyMode.NONE){
        ActivityUnsplashMain3Binding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        if (savedInstanceState == null){
            supportFragmentManager.commit {
                setReorderingAllowed(true)
                add<FeedsFragment3>(
                    containerViewId = R.id.container,
                    tag = FeedsFragment3::class.java.name
                )
            }
        }
    }
}