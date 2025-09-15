package com.example.myapplication.flow.channel

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main():Unit = runBlocking {
    val channel = Channel<Int>()

    launch {
        for (i in 1..5){
            val v = i*i
            println("sending ${v}")
            channel.send(v)
            println("sent ${v}")
            delay(1000)
        }
    }

    launch {
        repeat(5){
            val v = channel.receive()
            println("receiver ${v}")
        }
    }
}