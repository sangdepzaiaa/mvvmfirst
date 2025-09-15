package com.example.myapplication.flow

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking

fun exception() = flow<Int> {
     for (i in 3 downTo -3){
         emit(i)
     }
}

fun main() : Unit = runBlocking {
        exception().
            onEach {
                delay(1000)
            }
            .onEach { value ->
                val result = 10 / value
                println(result)
            }
            .catch { e -> println("caugh $e") }
                .collect {value->
        }
}
// catch chir baứt lỗi từ chính nó đổ về trước, onEach sử lý logic
// dung try catch cũng dc

