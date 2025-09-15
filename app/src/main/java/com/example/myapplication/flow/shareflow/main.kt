package com.example.myapplication.flow.shareflow

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

//fun coldflow(): Flow<Int> = flow {
//    println(">>>  collecting")
//    emit(1)
//}
//
//fun main():Unit = runBlocking {
//    println("hello")
//    val cold = coldflow()
//    launch {
//        cold.collect{value -> println("[1] $value") }
//    }
//
//    launch {
//        cold.collect{value -> println("[2] $value") }
//    }
//}

fun main():Unit = runBlocking {
    println("hello")
    val shareflow: MutableSharedFlow<Int> = MutableSharedFlow<Int>()

    launch {
        delay(100)
        shareflow.emit(1)
    }

    launch {
        shareflow.collect{value -> println(">>> [1] $value") }
    }

    launch {
        shareflow.collect{value -> println(">>> [2] $value") }
    }

}