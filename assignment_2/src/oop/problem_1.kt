package oop

class BankAccount(val accountID: String, var balance: Double) {


    constructor() : this("Default-ID", 0.0)

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposited $amount")
            println("New balance: $balance")
        } else {
            println("Invalid deposit amount")
        }
    }

    fun withdraw(amount: Double) {
        if (amount <= balance && amount > 0) {
            balance -= amount
            println("Withdrew $amount -> New balance: $balance")
        } else {
            println("Error: Insufficient balance to withdraw $amount")
        }
    }
}

fun main() {
    val account1 = BankAccount("ACC-101", 1000.0)
    println("Account ${account1.accountID} created with balance: ${account1.balance}")

    account1.deposit(500.0)
    account1.withdraw(400.0)
    account1.withdraw(2000.0)

    println("---")
    val account2 = BankAccount()
    println("Account ${account2.accountID} created with balance: ${account2.balance}")
}