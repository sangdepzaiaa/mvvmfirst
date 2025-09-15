package com.example.myapplication.flow.channel

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.runBlocking

fun main():Unit = runBlocking {
    val v = Channel<Int>()
    v.close()
    println(v.receiveCatching())
}