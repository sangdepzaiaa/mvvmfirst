package com.example.myapplication.flow

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main():Unit = runBlocking {
   val result =  channelFlow<Int> {
       launch {
           launch {
               repeat(3) {
                   delay(1000)
                   send(1)
               }
           }
       }
   }

   result.collect{
       println("emit $it")
   }
    println("done")
}