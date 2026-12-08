// Пример:
// val acc = BankAccount(100.0)
// acc.deposit(50.0)         → balance = 150.0
// acc.withdraw(200.0)       → IllegalArgumentException
// acc.getBalance()          → 150.0

class BankAccount(initial: Double) {
    private var balance: Double = initial

    fun getBalance(): Double {
        return balance }

    fun deposit(amount: Double) {
        require( amount > 0.0) {"amount must be greater than 0"}
    balance += amount}

    fun withdraw(amount: Double) {
        require( amount <= balance) {"IllegalArgumentException"}
    balance -= amount}



}

fun main() {
}