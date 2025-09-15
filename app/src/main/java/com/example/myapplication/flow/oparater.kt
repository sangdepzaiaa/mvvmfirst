package com.example.myapplication.flow

import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.transform
import kotlinx.coroutines.runBlocking

fun main():Unit = runBlocking {
//    val flow = (1..10)
//        .asFlow()
////        .map { it*it }
////        .filter { it % 2 == 0}
//        .transform<Int,Int> {
//            emit(it*10)
//        }
//        .collect(::println)


//    flowOf(1,1,2,3,3,4,5,5)
//        .distinctUntilChanged()
//        .collect(::println)

    val flow1 = flow {
        repeat(5){
            kotlinx.coroutines.delay(100)
            emit(it + 1)
        }
    }
   val flow2= flowOf("A","B","C","D","E")
    val combine = flow1.combine(flow2){a,b->"$a -> $b"} // có thể dùng zip = combine
        combine.collect{
            println(it)
        }

}