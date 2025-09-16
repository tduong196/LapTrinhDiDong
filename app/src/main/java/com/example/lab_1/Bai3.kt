package com.example.lab_1

import androidx.appcompat.app.AppCompatActivity

fun main() {
    val numbers = listOf(0, 3, 8, 4, 0, 5, 5, 8, 9, 2)
    val setOfNumbers = numbers.toSet()
    println("Original list: $numbers")
    println("Set (no duplicates): $setOfNumbers")

    val set1 = setOf(1, 2, 3)
    val set2 = mutableSetOf(3, 4, 5)
    println("Intersect: ${set1 intersect set2}")
    println("Union: ${set1 union set2}")

    val peopleAges = mutableMapOf(
        "Fred" to 30,
        "Ann" to 23
    )
    peopleAges.put("Barbara", 42)
    peopleAges["Joe"] = 51

    peopleAges.forEach { print("${it.key} is ${it.value}, ") }
    println()
    println(peopleAges.map { "${it.key} is ${it.value}" }.joinToString(", "))
    val filteredNames = peopleAges.filter { it.key.length < 4 }
    println("Filtered names: $filteredNames")

    val words = listOf("about", "acute", "balloon", "best", "brief", "class")
    val filteredWords = words
        .filter { it.startsWith("b", ignoreCase = true) }
        .shuffled()
        .take(2)
        .sorted()
    println("Filtered words: $filteredWords")

    val arguments: Map<String, String>? = mapOf("letter" to "A")
    var letterId = ""
    arguments?.let {
        letterId = it["letter"].toString()
    }
    println("letterId from let: $letterId")

    val person = StringBuilder().apply {
        append("Hello, ")
        append("World!")
    }
    println(person.toString())

    val _currentScrambledWord = "test"
    val currentScrambledWord = _currentScrambledWord
    println("Word: $currentScrambledWord")

    fun getCurrentScrambledWord(): String {
        return _currentScrambledWord
    }
    println("Word from function: ${getCurrentScrambledWord()}")

    val intent: Map<String, String>? = null
    val safeLetterId = intent?.get("letter") ?: "Unknown"
    println("Letter id (safe): $safeLetterId")

    val triple: (Int) -> Int = { a: Int -> a * 3 }
    println("Triple of 5 = ${triple(5)}")

    println("Access LETTER: ${DetailActivity.LETTER}")

    var quantity: Int? = null
    println("Quantity: ${quantity ?: 0}")
    quantity = 4
    println("Quantity: ${quantity ?: 0}")

    val wordManager = WordManager()
    println("Word from class: ${wordManager.currentScrambledWord}")
}

class WordManager {
    private var _currentScrambledWord = "test"

    val currentScrambledWord: String
        get() = _currentScrambledWord

    fun updateWord(newWord: String) {
        _currentScrambledWord = newWord
    }
}

class DetailActivity: AppCompatActivity() {
    companion object {
        const val LETTER = "letter"
    }
}