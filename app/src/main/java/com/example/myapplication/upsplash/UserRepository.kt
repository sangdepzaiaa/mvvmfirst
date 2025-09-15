package com.example.myapplication.upsplash

import androidx.appcompat.app.AppCompatActivity
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val remote : UserRemote,
    private val local : UserLocal
) {
    init {
        println(">>> $this::init remote =$remote local =$local")
    }
}

class UserLocal @Inject constructor(
    private val userDao: UserDao
){
    init {
        println(">>> $this::init userDao =$userDao")
    }
}

class UserRemote @Inject constructor(
    private val userService: UserService
){
    init {
        println(">>> $this::init userService =$userService")
    }
}

class UserService @Inject constructor(){
    init {
        println(">>> $this::init ")
    }
}

class UserDao @Inject constructor(){
    init {
        println(">>> $this::init ")
    }
}

//@AndroidEntryPoint
//class Example : AppCompatActivity(){
//      @Inject lateinit var userRepository: UserRepository
//}
