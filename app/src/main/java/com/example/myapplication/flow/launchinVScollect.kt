package com.example.myapplication.flow

import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking

fun main():Unit = runBlocking {
    flow<Int> {
        emit(1)
        emit(1)
        emit(1)
    }.onEach { println("emit $it") }
        .launchIn(this)
    println("done")
}