fun add(a: Int, b: Int): Int = a + b

fun sub(a: Int, b: Int): Int = a - b

fun mul(a: Int, b: Int): Int = a * b

fun div(a: Int, b: Int): Int? =
    if (b == 0) null else a / b

fun main() {
    println("add(3, 4)   → ${add(3, 4)}")
    println("sub(10, 4)   → ${sub(10, 4)}")
    println("mul(6, 7)    → ${mul(6, 7)}")
    println("div(10, 2)   → ${div(10, 2)}")
    println("div(10, 0)   → ${div(10, 0)}")
}