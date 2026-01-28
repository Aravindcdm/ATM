package atmApplication

import java.time.LocalDate
import java.time.format.DateTimeFormatter

//  if I keep this as data class, then balance, atm pin all these things gets exposed.
//  more over, if I want to extend more accounts like savings, personal etc. by not keeping it as a data class.
class Account(
    var user: User,
    val accountNumber: AccountNumber,
    private var balance: Double = 1000.0,
    private var atmPin: Pin,
    private val transactionHistory : MutableList<Transaction> = mutableListOf(),
//  val transactionHistory : Map<LocalDate , MutableList<Transaction>>
) {
    private val DAILY_LIMIT = 25000.0
    fun getBalance() : Double {
        return balance
    }
    fun deposit(amount: Double) {
        this.balance += amount
        transactionHistory.add(Transaction(amount, Transaction.DEPOSIT))
    }
    fun withdraw(amount: Double) {
        if(this.balance < amount) throw InsufficientBalanceException("Insufficient balance")
        if(todaySpent() + amount > DAILY_LIMIT) throw InvalidStateException("Exceeds the Daily Limit.")
        this.balance -= amount
        transactionHistory.add(Transaction(amount, Transaction.WITHDRAW))
    }
    fun transferTo(receiver : Account, amount: Double) {
        if (this.accountNumber == receiver.accountNumber)
            throw InvalidStateException("Cannot transfer to same account")
        if (this.balance < amount) throw InsufficientBalanceException("Insufficient balance")
        if(todaySpent() + amount > DAILY_LIMIT) throw InvalidStateException("Exceeds the Daily Limit.")
        balance -= amount
        receiver.balance += amount

        transactionHistory.add(Transaction(amount, Transaction.TRANSFER_SENT(this.accountNumber , receiver.accountNumber)))
        receiver.transactionHistory.add(Transaction(amount, Transaction.TRANSFER_RECEIVED(this.accountNumber, receiver.accountNumber)))
    }
    fun getStatement(){
        transactionHistory.asReversed().take(5).forEach { println(it)}
    }
    fun validatePin(pin : String) : Boolean {
        return this.atmPin == Pin(pin)
    }
    fun updatePin(pin : String){
            this.atmPin = Pin(pin)
    }
    fun generateStatement(){
        println("===============================================Statement===============================================")
        //println("S.no%-6s Amount%-15s Type%-30s Time%-15s Date%-15s")
        println(
            String.format(
                "%-6s %-15s %-50s %-15s %-15s",
                "S.no",
                " Amount",
                " Type",
                " Time",
                " Date"
            )
        )
        println("=======================================================================================================")
        //  Recent 5 Transactions
        transactionHistory.asReversed().take(5).forEachIndexed { index, it ->
            println("${index+1}.      " + String.format("%-15.2f ", it.component1()) + String.format("%-50s ", it.component2()) + String.format("%-15s ", it.component3().format(
                DateTimeFormatter.ofPattern("hh:mm:ss a"))) + String.format("%-15s ", it.component4()))
        }
        println("=======================================================================================================")
    }
    private fun todaySpent(): Double =
        transactionHistory
            .filter {
                it.date == LocalDate.now() &&
                        (it.type is Transaction.WITHDRAW || it.type is Transaction.TRANSFER_SENT)
            }
            .sumOf { it.amount }

//    fun generateStatement(){
//        println("========================================Statement======================================")
//        println("")
//        transactionHistory.asReversed().take(5).forEachIndexed { index, it ->
//            val comp1 = it.component1()
//            println("$index " + String.format("%5f ", it.component1()) + String.format("%5s ", it.component2()) + String.format("%5s ", it.component3()) + String.format("%5s ", it.component4()))
//        }
//        println("=======================================================================================")
//    }
}