package com.example.lab_1

fun main() {
    println("Hello, world!")
    val age = 5
    val name = "Rover"
    println("You are already ${age} years old, ${name}!")

    printHello()
    printBorder("=", 10)
    val result = rollDice()
    println("You rolled: $result")

    if (result > 3) {
        println("Big roll!")
    } else {
        println("Small roll!")
    }

    when (result) {
        1 -> println("So sorry! You rolled a 1. Try again!")
        2 -> println("Sadly, you rolled a 2. Try again!")
        3 -> println("Unfortunately, you rolled a 3. Try again!")
        4 -> println("No luck! You rolled a 4. Try again!")
        5 -> println("Don't cry! You rolled a 5. Try again!")
        6 -> println("Apologies! you rolled a 6. Try again!")
    }

    //Lớp
    val myFirstDice = Dice(6)
    println("My dice rolled: ${myFirstDice.roll()}")
}
fun printHello() {
    println("Hello Kotlin")
}

fun printBorder(border: String, timesToRepeat: Int) {
    repeat(timesToRepeat) {
        print(border)
    }
    println()
}

fun rollDice(): Int {
    return (1..6).random()
}

class Dice(val numSides: Int) {
    fun roll(): Int {
        return (1..numSides).random()
    }
}
