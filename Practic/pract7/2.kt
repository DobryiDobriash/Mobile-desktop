fun applyTwice(x: Int, f: (Int) -> Int): Int {
    return f(f(x))
}

fun main() {
    println(applyTwice(3) { it * 2 })   // 12
    println(applyTwice(5) { it + 1 })   // 7
}