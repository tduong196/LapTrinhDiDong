package com.example.lab_1


import kotlin.math.PI

//Lớp trừu tượng
abstract class Dwelling {
    abstract val buildingMaterial: String
    abstract fun floorArea(): Double
}

//Lớp mở rộng và kế thừa
open class RoundHut(val residents: Int) : Dwelling() {
    override val buildingMaterial = "Straw"
    override fun floorArea(): Double {
        return 3.14 * residents * 2
    }
}

class SquareCabin(val side: Int) : Dwelling() {
    override val buildingMaterial = "Wood"
    override fun floorArea(): Double {
        return (side * side).toDouble()
    }
}

open class RoundTower(val floors: Int, residents: Int) : RoundHut(residents) {
    override fun floorArea(): Double {
        return super.floorArea() * floors
    }
}

fun main() {
    println("=== LỚP ===")
    val hut = RoundHut(2)
    val cabin = SquareCabin(4)
    val tower = RoundTower(3, 2)

    println("Hut floor area = ${hut.floorArea()}")
    println("Cabin floor area = ${cabin.floorArea()}")
    println("Tower floor area = ${tower.floorArea()}")

    // ===== Danh sách =====
    println("\n=== DANH SÁCH ===")
    val numbers = listOf(1, 2, 3, 4, 5, 6)
    println("Size: ${numbers.size}")
    println("First element: ${numbers[0]}")
    println("Reversed: ${listOf("red", "blue", "green").reversed()}")

    val entrees = mutableListOf<String>()
    entrees.add("spaghetti")
    println("After add: $entrees")
    entrees[0] = "lasagna"
    println("After update: $entrees")
    entrees.remove("lasagna")
    println("After remove: $entrees")

    println("\n=== VÒNG LẶP ===")
    val myList = listOf("A", "B", "C")
    for (element in myList) {
        println("For loop: $element")
    }

    var index = 0
    while (index < myList.size) {
        println("While loop: ${myList[index]}")
        index++
    }

    //Chuỗi
    println("\n=== CHUỖI ===")
    val name = "Android"
    println("Length of $name = ${name.length}")

    val number = 10
    println("$number people")
    val groups = 5
    println("${number * groups} people")

    println("\n=== KHÁC ===")
    var a = 10
    var b = 2
    a += b
    println("a += b => $a")
    a *= b
    println("a *= b => $a")

    // with
    with(cabin) {
        println("Material: $buildingMaterial")
        println("Floor area: ${floorArea()}")
    }
    val radius = 5.0
    println("Area of circle = ${PI * radius * radius}")
    println("Area (qualified) = ${kotlin.math.PI * radius * radius}")

    // Xâu chuỗi lời gọi
    val stringInTextField = "ServiceCost: 100".toString()
    println("Chained call: $stringInTextField")

    // vararg
    fun addToppings(vararg toppings: String) {
        println("Toppings: ${toppings.joinToString()}")
    }
    addToppings("Cheese", "Mushroom", "Pepperoni")
}
