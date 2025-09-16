package com.example.affirmations.model

import kotlin.math.PI

// Định nghĩa class SquareCabin để mã main chạy được
class SquareCabin(val capacity: Int, val length: Double) {
    val buildingMaterial: String = "Wood"

    // Hàm trả về true nếu còn chỗ (ở ví dụ này: capacity > 0)
    fun hasRoom(): Boolean = capacity > 0

    fun floorArea(): Double = length * length
}

fun main() {
    var a = 10
    var b = 5

    a += b // a = a + b
    a -= b // a = a - b
    a *= b // a = a * b
    a /= b // a = a / b  (chia nguyên nếu a và b là Int)

    val squareCabin = SquareCabin(4, 10.0)

    with(squareCabin) {
        println("Capacity: $capacity")
        println("Material: $buildingMaterial")
        println("Has room?: ${hasRoom()}")
    }

    val radius = 5.0
    println("Diện tích hình tròn: ${PI * radius * radius}")
}

// Ví dụ hàm vararg (đã sửa: không dùng `val` trong vararg)
fun addToppings(vararg toppings: String) {
    for (topping in toppings) {
        println("Added topping: $topping")
    }
}
