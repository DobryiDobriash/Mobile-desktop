interface Shape {
    fun area(): Double
    fun describe(): String = "Фигура: ${area()}"
}

interface Named {
    val name: String
}

class Circle(val radius: Double) : Shape, Named {
    override val name: String = "Круг"
    override fun area(): Double = Math.PI * radius * radius
}

fun main() {
    val c = Circle(2.0)
    println("name = ${c.name}")
    println("area = %.2f".format(c.area()))
    println("describe = ${c.describe()}")
}