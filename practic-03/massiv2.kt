fun main() {
    val nums = intArrayOf(4, 8, 15, 16, 23, 42)
    
    val sumBuiltin = nums.sum()
    val avgBuiltin = nums.average()

    var total = 0
    for (x in nums) {
        total += x
    }
    val sumManual = total
    val avgManual = total.toDouble() / nums.size

    println("sum (builtin) = $sumBuiltin")
    println("avg (builtin) = $avgBuiltin")
    println("sum (manual)  = $sumManual")
    println("avg (manual)  = $avgManual")
}