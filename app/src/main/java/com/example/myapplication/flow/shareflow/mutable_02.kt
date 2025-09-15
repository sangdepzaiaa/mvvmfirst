package com.example.myapplication.flow.shareflow

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.seconds

fun main():Unit = runBlocking {
        val mutable = MutableSharedFlow<Int>(
            replay = 0,
            extraBufferCapacity = 8,
            onBufferOverflow = BufferOverflow.SUSPEND
        )
    val scope = CoroutineScope(Dispatchers.IO)

    mutable
        .onEach { event -> println("fast $event") }
        .launchIn(scope)

    mutable
        .onEach { event -> println("slow $event")
        delay(3000)
        }
        .launchIn(scope)

    scope.launch {
        repeat(20){index ->
            println("### $index")
            mutable.emit(index)
            println("<<< $index")
        }
    }
    delay(130.seconds)
    scope.cancel()
    println("DONE")
}