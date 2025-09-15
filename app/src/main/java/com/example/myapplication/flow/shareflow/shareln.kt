package com.example.myapplication.flow.shareflow

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.shareIn
import kotlinx.coroutines.runBlocking

fun getColdflow2():Flow<Int> =
    flow {
        println("start flow")
        repeat(5){index ->
            println("$index")
            emit(1)
            delay(1000)
        }
    }.onCompletion {
        println("done flow")
    }

fun main():Unit = runBlocking {
    val mutable:Flow<Int> = getColdflow2()

    val scope = CoroutineScope(Dispatchers.IO)

     val shareflow:SharedFlow<Int> = mutable.shareIn(
         scope = scope,
         started = SharingStarted.Eagerly,
         replay = 1
     )

    println("before delay 5s")
    delay(5000)
    println("after delay 5s")

    println("start collect share flow")
  shareflow
        .onEach { value -> println("1 $value") }
        .launchIn(scope)



 shareflow
        .onEach { value -> println("2 $value") }
        .launchIn(scope)


    delay(5000)
    scope.cancel()
    println("cancel")
}