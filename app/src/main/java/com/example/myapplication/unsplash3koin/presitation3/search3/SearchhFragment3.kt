package com.example.myapplication.unsplash3koin.presitation3.search3

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.myapplication.Fragments.BaseFragment1WithViewBinding
import com.example.myapplication.databinding.FragmentSearchh3Binding
import com.example.myapplication.unsplash3koin.UnsplashServiceLocator3
import com.example.myapplication.unsplash3koin.di.Logger
import com.example.myapplication.unsplash3koin.di.MySharePreferences
import com.example.myapplication.unsplash3koin.presitation3.search3.photo3.SearchPhotoFragment3
import com.example.myapplication.unsplash3koin.presitation3.search3.user3.SearchUserFragment3
import com.google.android.material.tabs.TabLayoutMediator
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel
import org.koin.core.qualifier.named


class SearchhFragment3 : BaseFragment1WithViewBinding<FragmentSearchh3Binding>(
    inflateViewBinding = FragmentSearchh3Binding::inflate,
){
    private val vm by activityViewModel<SearchViewModel3>(
//        factoryProducer = {
//            viewModelFactory {
//                addInitializer(SearchViewModel3::class){
//                    SearchViewModel3(unsplashApiService = UnsplashServiceLocator3.unsplashApiService)
//                }
//            }
//        }
    )
    private val share: MySharePreferences by inject()
    private val fileLogger: Logger by inject(qualifier = named("filelogger"))
    private val synxLogger: Logger by inject(qualifier = named("synxlogger"))

//    private val feedCollectionItemAdapter by lazy {
//        FeedCollectionItemAdapter(
//            onCLick = ::onClick,
//            requestManager = Glide.with(this@SearchhFragment)
//        )
//    }
//
//    private fun onClick(collectionsItem: FeedCollectionUiState.CollectionsItem) {
//       startActivity(Intent(requireContext(),DemoFragment::class.java))
//    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupView()
        setupViewGer()
        share.saveData("key","kotlin07")
        Log.d("searchfragment","oncreate: ${share.hashCode()}")
        Log.d("searchfragment","filelogger: ${fileLogger.hashCode()}")

        fileLogger.logger("From file logger xsm")
        synxLogger.logger("From file synx xsm")
    }

    private fun setupView() {
        binding.run {
            toolbar.setOnClickListener {
                parentFragmentManager.popBackStack()
            }
            searchEditText.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

                }

                override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

                }

                override fun afterTextChanged(p0: Editable?) {
                    vm.setQuery(p0.toString())

                    Log.d("searchfragment","Aftertextchange: ${share.getData("key")}")
                }

            })
        }
    }

    private fun setupViewGer() {
        binding.viewpager.run {
            adapter = viewpagerAdapter(this@SearchhFragment3)

            TabLayoutMediator(
                binding.tablayout,
                this
            ){tab, position ->
                tab.text = when(position){
                    0 -> "Photos"
                    1 -> "Users"
                    else -> error("error $position")
                }
            }.attach()
        }
    }
}

class viewpagerAdapter(fragment: Fragment): FragmentStateAdapter(fragment){
    override fun getItemCount(): Int {
        return 2
    }

    override fun createFragment(position: Int): Fragment {
        return when(position){
            0 -> SearchPhotoFragment3.newInstance()
            1 -> SearchUserFragment3.instance()
            else -> error("error $position")
        }
    }

}