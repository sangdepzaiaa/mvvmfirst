package com.example.myapplication.flow.channel

import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main():Unit = runBlocking {
    Channel.BUFFERED
    Channel.RENDEZVOUS
    Channel.CONFLATED
    Channel.UNLIMITED

    val channel = Channel<Int>(
        capacity = Channel.RENDEZVOUS,
        onBufferOverflow = BufferOverflow.SUSPEND
    )

    launch {
        repeat(10){
            println("sending $it to $channel")
            channel.send(it)
            delay(10)
            println("sent $it to $channel")
            println("=".repeat(2))
        }
        channel.close()
    }

    launch {
        for(v in channel){
            println("recerved $v from $channel")
            delay(333)
        }
        println("done loop")
    }

}