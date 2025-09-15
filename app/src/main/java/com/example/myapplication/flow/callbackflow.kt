package com.example.myapplication.flow

import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.cancellable
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

interface websocketcallback{
    fun receid(message:Int)
}

class serivcetest{
    private var callback:websocketcallback?=null

    fun register(callback: websocketcallback){
        this.callback = callback
    }

    fun unregister(){
        callback = null
        println("unregister")
    }

    fun start(value: Int){
        callback?.receid(value)
    }
}

fun callbackflowsocket(): Flow<Int> = callbackFlow {
    val servicetest = serivcetest()

    val callback = object :websocketcallback{
        override fun receid(message: Int) {
            trySend(message)
        }
    }
    servicetest.register(callback)
    servicetest.start(1)
    servicetest.start(2)
    servicetest.start(3)
    servicetest.start(4)

    awaitClose{
        servicetest.unregister()
    }
}

fun main():Unit = runBlocking {
   launch {
       callbackflowsocket()
           .cancellable()
           .collect{
               if (it == 3 ){
                   cancel()
               }
               println("collect $it")
           }
   }
}