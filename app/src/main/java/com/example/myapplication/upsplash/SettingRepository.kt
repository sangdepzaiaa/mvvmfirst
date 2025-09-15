package com.example.myapplication.upsplash

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import androidx.preference.PreferenceManager
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Inject

@Suppress("unused")
@Module
@InstallIn(SingletonComponent::class)
internal interface SettingModule{

    @Binds
    fun provideSettingRepository(iml: fakeSettingRepository): SettingRepository

    companion object{
//        @Provides
//        fun provideSettingRepository(
//            prefs: SharedPreferences
//        ):SettingRepository{
//            return realSettingRepository(prefs)
//        }

        @Provides
        fun provodeSharePreference(
            @ApplicationContext
            context: Context
        ):SharedPreferences{
            return PreferenceManager.getDefaultSharedPreferences(context)
        }
    }
}

interface SettingRepository {
    fun isDarkMode():Boolean
    fun toggleDarkMode()
}

internal class realSettingRepository @Inject constructor(
    private val prefs: SharedPreferences
) : SettingRepository{
    override fun isDarkMode(): Boolean {
        return prefs.getBoolean(DARK_MODE,false)
    }

    override fun toggleDarkMode() {
        prefs.edit(commit = false){putBoolean(DARK_MODE, !isDarkMode())}
    }

    companion object{
        const val DARK_MODE = "dark mode"
    }

}

internal class fakeSettingRepository @Inject constructor() : SettingRepository{
    private var isDarkMode = false
    override fun isDarkMode(): Boolean = isDarkMode

    override fun toggleDarkMode() {
        isDarkMode = !isDarkMode
    }
}
