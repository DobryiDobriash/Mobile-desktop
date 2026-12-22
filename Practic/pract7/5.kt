fun main() {
    val nums = listOf(3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5, 8)

    val result = nums
        .filter { it % 2 == 0 }
        .map { it * it }
        .sortedDescending()
        .take(3)

    println(result) // [64, 36, 16]
}