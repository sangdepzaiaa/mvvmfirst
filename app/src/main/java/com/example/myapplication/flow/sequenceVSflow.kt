package com.example.myapplication.flow

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun createSequence(): Sequence<Int> = sequence {
    println(" sequence start ${System.currentTimeMillis()}")
    for (i in 1..3){
        yield(i)
    }
}

fun createFlow(): Flow<Int> = flow {
    for (k in 1..3){
        delay(1000)
            emit(k)
    }
}

fun main() : Unit = runBlocking {
//    createSequence().forEach {
//        println("cosuming $it")
//    }

    launch {
       println("currentThread ${Thread.currentThread().name}")
        for (i in 1..3){
            delay(1000)
            println(" emiting $i")
        }
    }

    createFlow().collect{
        println("cosuming $it")
    }

}