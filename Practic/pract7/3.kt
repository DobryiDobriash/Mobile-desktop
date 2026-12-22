fun makeAccumulator(start: Int): (Int) -> Int {
    var sum = start
    return { value ->
        sum += value
        sum
    }
}

fun main() {
    val acc = makeAccumulator(10)
    println(acc(5))   // 15
    println(acc(3))   // 18
    println(acc(10))  // 28
}