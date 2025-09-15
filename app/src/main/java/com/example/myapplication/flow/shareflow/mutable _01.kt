package com.example.myapplication.flow.shareflow

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() : Unit = runBlocking {
    val mutable = MutableSharedFlow<Int>(replay = 0)

    launch {
        mutable.emit(1)
        mutable.emit(2)
        delay(1000)
        mutable.emit(3)
        delay(5000)
        mutable.emit(4)
    }
    launch {
        println("[1]")
        mutable.collect{event -> println("$event") }
    }
    launch {
        delay(3000)
        println("[2]")
        mutable.collect{event -> println("$event") }
    }
}