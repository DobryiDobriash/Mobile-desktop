class Person {
    var name: String = "Ivan"
    var age: Int = 25
    override fun toString() = "Person(name=$name, age=$age)"
}

fun configurePerson(block: Person.() -> Unit): Person {
    val person = Person()
    person.block()
    return person
}

fun main() {
    val p = configurePerson {
        name = "Ivan"
        age = 25
    }
    println(p) // Person(name=Ivan, age=25)
}