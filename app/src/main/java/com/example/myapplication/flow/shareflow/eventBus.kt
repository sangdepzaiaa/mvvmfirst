package com.example.myapplication.flow.shareflow

import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class eventBus <T>{
    val _event = MutableSharedFlow<T>()
    val event: SharedFlow<T> = _event.asSharedFlow()
    suspend fun send(events : T){
        _event.emit(events)
    }
}

fun main():Unit = runBlocking{
    val bus = eventBus<Int>()

    launch {
        bus.event.collect{value -> println(">>>[1] $value") }
    }

    launch {
        bus.event.collect{value -> println(">>>[2] $value") }
    }

    delay(100)
    repeat(10){
        bus.send(it)
        delay(100)
    }

    delay(2000)
    this.cancel()
    println("cancel")

}