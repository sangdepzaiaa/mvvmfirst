package com.example.myapplication.flow.stateflow

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.transform
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.runBlocking

fun main():Unit = runBlocking {
    val s = MutableStateFlow(value = 0)

    s.onEach {
        println("$it")
        println("current ${s.value}")
    }.launchIn(this)

    delay(100)
    s.value = 1
    repeat(5){
        s.value = it
    }

    repeat(10){
        delay(100)
        s.value = 5
    }

    s.onEach { value -> println(">>> $value") }.launchIn(this)

    s.value =6
    s.value++
    s.tryEmit(8)
    s.emit(9)
    s.update { it + 1 }
}