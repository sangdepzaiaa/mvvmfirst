package com.example.myapplication.flow

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking

fun simpleFlow():Flow<Int> = flow<Int> {
    println("flow start ${System.currentTimeMillis()}")
    for (i in 1..3){
        println("emiting $i")
        emit(i)
    }
}

fun main()= runBlocking {
    val flow = simpleFlow()
    println("Calling simpleflow")
    flow.collect{}

    println("Calling simpleflow again")
    flow.collect{}

}

