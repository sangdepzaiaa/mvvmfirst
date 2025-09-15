package com.example.myapplication.flow.stateflow

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.runBlocking

fun getColdUpstreamFlow(): Flow<Int> =
    flow {
        println(">>> Start collecting cold flow...")

        repeat(5) { index ->
            println(">>> Emitting $index")
            emit(index)
            delay(1_000)
        }
    }.onCompletion {
        println(">>> Done collecting cold flow.")
    }

fun main(): Unit = runBlocking {
    val upstreamFlow: Flow<Int> = getColdUpstreamFlow()
    val scope = CoroutineScope(Dispatchers.IO)

    val stateFlow: StateFlow<Int> = upstreamFlow.stateIn(
        scope = scope,
        started = SharingStarted.Lazily,
        initialValue = -100,
    )

    println("Cur value is ${stateFlow.value}")

    println("Before delay 5s")
    delay(5_000)
    println("After delay 5s")

    println("--- START collecting shared flow ---")

    println("Cur value is ${stateFlow.value}")


    stateFlow
        .onEach { value -> println(">>> [1] $value") }
        .launchIn(scope)

    stateFlow
        .onEach { value -> println(">>> [2] $value") }
        .launchIn(scope)

    delay(5_000)
    scope.cancel()
    println("Scope is cancelled...")

    println("Cur value is ${stateFlow.value}")

}