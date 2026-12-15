package oop

fun main(): Unit {
    var bankAcc1: BankAccount = BankAccount(balance = 100.0)
    var bankAcc2: BankAccount = BankAccount(balance = 200.0)
    var bankAcc3: BankAccount = BankAccount(accountID = "12", balance = 300.0)
    println("id : ${bankAcc1.getId()} , balance: ${bankAcc1.getBalance()}")
    println("id : ${bankAcc2.getId()} , balance: ${bankAcc2.getBalance()}")
    println("id : ${bankAcc3.getId()} , balance: ${bankAcc3.getBalance()}")
    println("==============================================")
    bankAcc1.deposit(400.0)
    bankAcc2.deposit(500.0)
    bankAcc3.deposit(600.0)
    println("id : ${bankAcc1.getId()} , balance: ${bankAcc1.getBalance()}")
    println("id : ${bankAcc2.getId()} , balance: ${bankAcc2.getBalance()}")
    println("id : ${bankAcc3.getId()} , balance: ${bankAcc3.getBalance()}")
    println("==============================================")
    bankAcc1.withdraw(900.0)
    bankAcc2.withdraw(500.0)
    bankAcc3.withdraw(600.0)
    println("id : ${bankAcc1.getId()} , balance: ${bankAcc1.getBalance()}")
    println("id : ${bankAcc2.getId()} , balance: ${bankAcc2.getBalance()}")
    println("id : ${bankAcc3.getId()} , balance: ${bankAcc3.getBalance()}")
}

object singletonId {
    var id: Int = 1

}

class BankAccount(private var accountID: String, private var balance: Double) {
    constructor(balance: Double = 0.0) : this(accountID = "${singletonId.id++}", balance = balance)
    init {
        println("Account ACC-$accountID created with balance: $balance")
    }
    fun getBalance(): Double{
        return balance
    }
    fun getId(): String{
        return accountID
    }

    fun deposit(amount: Double): Unit {
        balance = balance + amount
    }

    fun withdraw(amount: Double): Unit {
        if (amount <= balance) {
            balance -= amount
        }else {
            print("Error: Insufficient balance to withdraw $amount\n")
        }
    }

}
