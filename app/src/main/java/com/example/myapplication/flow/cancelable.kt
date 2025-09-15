package com.example.myapplication.flow

import io.reactivex.rxjava3.functions.Cancellable
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.cancellable
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main():Unit = runBlocking {
    launch {
        (1..10)
            .asFlow()
            .onCompletion {
                if (it is CancellationException){
                    println("flow cancel")
                }
            }
            .cancellable()
            .collect{
                println("$it")
                if (it == 2){
                    cancel()
                }
            }
    }
}