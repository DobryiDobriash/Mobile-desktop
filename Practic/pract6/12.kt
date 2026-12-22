sealed class OrderStatus {
    data class New(val createdAt: Long) : OrderStatus()
    data class Paid(val amount: Double) : OrderStatus()
    data class Shipped(val tracking: String) : OrderStatus()
    object Cancelled : OrderStatus()
}

fun describe(s: OrderStatus): String = when (s) {
    is OrderStatus.New       -> "Новый заказ"
    is OrderStatus.Paid      -> "Оплачен на ${s.amount}"
    is OrderStatus.Shipped   -> "Отправлен, трек: ${s.tracking}"
    OrderStatus.Cancelled    -> "Отменён"
    // else не нужен — компилятор знает все варианты
}

fun main() {
    println(describe(OrderStatus.New(1700000000)))   
    println(describe(OrderStatus.Paid(1500.0)))
    println(describe(OrderStatus.Shipped("TRK-42")))
    println(describe(OrderStatus.Cancelled))
}