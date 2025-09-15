package com.example.myapplication.upsplash

import android.app.Activity
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.scopes.ActivityScoped
import javax.inject.Inject

@ActivityScoped
class ShareBitweenFragmentinActivity @Inject constructor(
    private val activity: Activity
){
    init {
        println("$this::init with activity $activity")
    }

    fun doSomething() = println("$this::doSomething")
}

//@AndroidEntryPoint
//class ortherActivity(): AppCompatActivity(){
//    @Inject
//    internal  lateinit var shareBitweenFragmentinActivity: ShareBitweenFragmentinActivity
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_demo_apiactivity)
//        shareBitweenFragmentinActivity.doSomething()
//    }
//}