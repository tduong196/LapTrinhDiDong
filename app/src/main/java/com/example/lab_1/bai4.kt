package com.example.lab_1

import kotlinx.coroutines.*

suspend fun getValue(): Double {
    delay(1000) // giả lập tác vụ lâu
    return Math.random()
}

suspend fun processValue() {
    val value = getValue()
    println("Processed value = ${value * 2}")
}

fun main() = runBlocking {
    println("=== Coroutine Demo ===")

    // GlobalScope.launch
    val job: Job = GlobalScope.launch {
        val output = getValue()
        println("GlobalScope launch value: $output")
    }

    // cancel demo
    job.cancel()

    // gọi suspend function từ suspend function
    processValue()

    // runBlocking chờ hoàn tất
    val output = getValue()
    println("runBlocking result: $output")

    // async/await
    val deferred = async { getValue() }
    println("Async output = ${deferred.await()}")

    // ===== Object =====
    println("=== Object Demo ===")
    println(DataProviderManager.name)

    // ===== Exception =====
    println("=== Exception Demo ===")
    try {
        val x = 5 / 0
    } catch (e: Exception) {
        println("Caught exception: ${e.message}")
    }

    // ===== Enum =====
    println("=== Enum Demo ===")
    val direction = Direction.NORTH
    when (direction) {
        Direction.NORTH -> println("Go North")
        Direction.SOUTH -> println("Go South")
        Direction.WEST -> println("Go West")
        Direction.EAST -> println("Go East")
    }
}

// ===== Object =====
object DataProviderManager {
    val name = "DataProvider"
}

// ===== Enum =====
enum class Direction {
    NORTH, SOUTH, WEST, EAST
}
