package com.example.myapplication.flow

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking

fun simpleFlow1(): Flow<Int> = flow<Int> {
    emit(1)
    emit(2)
}
fun main() = runBlocking{
    val secondflow : Flow<Int> = flowOf(1,2,3,4,5,6)

//    secondflow.collect{
//        println("collect $it")
//    }
//
//    listOf("a","b","c").asFlow().collect{
//        println("collect $it")
//    }

    flow<Int>{
        delay(2000)
        emit(1)
        emitAll(secondflow)
    }.filter { it % 2 == 0 }
        .collect{
        println("collect $it")
    }
}