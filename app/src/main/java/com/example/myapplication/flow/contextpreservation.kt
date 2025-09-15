package com.example.myapplication.flow

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

fun foo():Flow<Int> = flow {
    println("flow start ${currentCoroutineContext()}")
        for (i in 1..3){
            Thread.sleep(1000)
            emit(i)
        }
}.flowOn(Dispatchers.Default)

fun main():Unit = runBlocking {

    launch(Dispatchers.Default) {
        (1..5)
                .asFlow()
            .onEach {
                println("eee ${currentCoroutineContext()}")
            }
            .flowOn(Dispatchers.IO)
            .flowOn(Dispatchers.Default)
            .collect{
                println("collect ${currentCoroutineContext()}")
            }
    }

//  foo().collect{it ->
//      println(it)
//
//  }
}