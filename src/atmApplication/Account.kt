package atmApplication

class Account(
    var user: User,
    val accountNumber: String,
    private var balance: Double = 1000.0,
    private var atmPin: Pin,
    val transactionHistory : MutableList<Transaction> = mutableListOf(),
//  val transactionHistory : Map<LocalDate , MutableList<Transaction>>
) {
    fun getBalance() : Double {
        return balance
    }
    fun deposit(amount: Double) {
        this.balance += amount
        transactionHistory.add(Transaction(amount, Transaction.DEPOSIT))
    }
    fun withdraw(amount: Double) {
        if(this.balance < amount) throw InsufficientBalanceException("Insufficient balance")
        this.balance -= amount
        transactionHistory.add(Transaction(amount, Transaction.WITHDRAWAL))
    }
    fun transferTo(receiver : Account, amount: Double) {
        if (this.accountNumber == receiver.accountNumber)
            throw InvalidStateException("Cannot transfer to same account")
        if (this.balance < amount) throw InsufficientBalanceException("Insufficient balance")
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
}