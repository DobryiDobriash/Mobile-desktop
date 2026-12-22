// Ваша реализация:
val isPositive: (Int) -> Boolean = { it > 0 }

fun main() {
    println(isPositive(5))   // true
    println(isPositive(0))   // false
    println(isPositive(-3))  // false
}