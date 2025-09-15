package com.example.myapplication.upsplash

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.fragment.app.commit
import androidx.fragment.app.add
import androidx.lifecycle.lifecycleScope
import com.example.myapplication.R
import com.example.myapplication.databinding.ActivityUnsplashMainBinding
import com.example.myapplication.upsplash.presitation.feed.FeedsFragment
import com.example.myapplication.upsplash.presitation.feed.collection.FeedCollectionFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class UnsplashMainActivity :AppCompatActivity(){
    private val binding by lazy(LazyThreadSafetyMode.NONE){
        ActivityUnsplashMainBinding.inflate(layoutInflater)
    }
    @Inject
    internal lateinit var userRepository:UserRepository

    @Inject lateinit var  userRepository2:UserRepository

    @Inject
    internal lateinit var settingRepository: SettingRepository

    @Inject
    @DemoBaseUrlQualifier
    internal lateinit var basUrl: String

    @Inject
    @DemoApiKeyQualifier
    internal  lateinit var apikey:String

    @Inject
    internal  lateinit var shareBitweenFragmentinActivity: ShareBitweenFragmentinActivity
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        if (savedInstanceState == null){
            supportFragmentManager.commit {
                setReorderingAllowed(true)
                add<FeedsFragment>(
                    containerViewId = R.id.container,
                    tag = FeedsFragment::class.java.name
                )
            }
        }
       println(">>> userRepository:$userRepository")
        println(">> userRepository:$userRepository2")
        println(">>> settingRepository $settingRepository")
        println(">>> isDarkMode ${settingRepository.isDarkMode()}")
        settingRepository.toggleDarkMode()
        println(">>> isDarkMode ${settingRepository.isDarkMode()}")
        println(">>> baseUrl $basUrl")
        println(">>> apikey $apikey")
        shareBitweenFragmentinActivity.doSomething()

    }

//    override fun onResume() {
//        super.onResume()
//        lifecycleScope.launch {
//            delay(7_000)
//            startActivity(Intent(this@UnsplashMainActivity,ortherActivity::class.java))
//        }
//    }
}