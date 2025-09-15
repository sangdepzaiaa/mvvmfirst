package com.example.myapplication.flow

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking

fun requestflow(i:Int) = flow{
  emit("$i : first")
    delay(500)
    emit("$i: second")

}

fun main():Unit = runBlocking {
    (1..3)
        .asFlow()
        .onEach { delay(100) }
        .flatMapConcat { requestflow(it) } // flatmapmerge,flatmaplatest
        .collect{
            println(it)
        }

    val a:Int = flowOf(1,2,3,4  ).first()   //single()
}
