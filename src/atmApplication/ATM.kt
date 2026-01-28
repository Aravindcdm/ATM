package atmApplication

object ATM {

     private enum class Flow {
        READ_CARD,
        CHOICE,
        CHECK_BALANCE,
        DEPOSIT,
        WITHDRAW,
        FUND_TRANSFER,
        STATEMENT,
        EJECT,
        END
    }

    private var currentFlow = Flow.READ_CARD

    fun start() {
        while (currentFlow != Flow.END) {
            when (currentFlow) {
                Flow.READ_CARD -> handleReadCard()
                Flow.CHOICE -> handleChoice()
                Flow.CHECK_BALANCE -> handleBalance()
                Flow.DEPOSIT -> handleDeposit()
                Flow.WITHDRAW -> handleWithdraw()
                Flow.FUND_TRANSFER -> handleFundTransfer()
                Flow.STATEMENT -> handleStatement()
                Flow.EJECT -> handleEject()
                Flow.END -> return
            }
        }
    }

    private fun handleReadCard() {
        lateinit var card : Card
        try {
            card = DataStore.findCard(Reader.readInt("Enter card number:"))
            while(true) {
                if(card.verifyPin(Reader.readLine("Enter Pin: "))) {
                    Session.login(card)
                    println(card)
                    currentFlow = Flow.CHOICE
                    break
                }
            }
        } catch (e: MaxPinAttemptsException) {
            println(e.message)
            handleForgotPin(card)
            return
        } catch (e: Exception) {
            println("${e.message}") //${e.javaClass.simpleName} :
        }
    }

    private fun handleChoice() {
        currentFlow = when (
            Reader.readInt(
                """
                    
                1. Check Balance
                2. Deposit
                3. Withdraw
                4. Fund Transfer
                5. Mini Statement
                0. Eject
                Select: 
                """.trimIndent()
            )
        ) {
            1 -> Flow.CHECK_BALANCE
            2 -> Flow.DEPOSIT
            3 -> Flow.WITHDRAW
            4 -> Flow.FUND_TRANSFER
            5 -> Flow.STATEMENT
            0 -> Flow.EJECT
            else -> Flow.CHOICE.also { println("Enter valid option") }
        }
    }

    private fun handleBalance() {
        val card = Session.card ?: return reset()
        println(String.format("Available Balance: ₹%.2f", card.account.getBalance()))
        currentFlow = Flow.CHOICE
    }

    private fun handleDeposit() {
        val card = Session.card ?: return reset()
        val amount = Reader.getAmount("Enter Amount: ")
        card.account.deposit(amount)
        println("₹$amount deposited successfully.")
        currentFlow = Flow.CHOICE
    }

    private fun handleWithdraw() {
        val card = Session.card ?: return reset()
        try {
            val amount = Reader.getAmount("Enter Amount: ")
            card.account.withdraw(amount)
            println("₹$amount withdrawn successfully.")
        } catch (e: InsufficientBalanceException) {
            println(e.message)
        } catch (e: InvalidStateException) {
            println(e.message)
        }
        currentFlow = Flow.CHOICE
    }

    private fun handleFundTransfer() {
        val senderCard = Session.card ?: return reset()
        try {
            val targetAccountNumber = Reader.getAccountNo("Enter destination account number: ")
            val receiverAccount = DataStore.findAccount(targetAccountNumber)
            val amount = Reader.getAmount("Enter amount: ")
            senderCard.account.transferTo(receiverAccount, amount)
            println("Transfer successful")
            currentFlow = Flow.CHOICE
        } catch (e: InsufficientBalanceException) {
            println(e.message)
        } catch (e: InvalidStateException) {
            println("${e.message}")
        } catch (e: AccountNotFoundException) {
            println("${e.message}")
        }
        //currentFlow = Flow.CHOICE
    }

    private fun handleStatement() {
        val card = Session.card ?: return reset()
        card.account.generateStatement()
        currentFlow = Flow.CHOICE
    }

    private fun handleEject() {
        Session.eject()
        println("Card Ejected.")

        while (true) {
            when (
                Reader.readInt(
                    """
                1. Insert card
                0. End
                Select: 
                """.trimIndent()
                )
            ) {
                1 -> {
                    reset()
                    return
                }
                0 -> {
                    currentFlow = Flow.END.also { println("End successfully.\nThank You for visiting!") }
                    return
                }
                else -> println("Invalid option, try again.")
            }
        }
    }

    private fun reset() {
        currentFlow = Flow.READ_CARD
    }

    private fun handleForgotPin(card: Card) {
        while(true) {
            try {
                val mobile = MobileNumber(Reader.readLine("Enter registered mobile number: "))
                if (mobile != card.account.user.mobileNumber) {
                    println("Mobile number mismatch")
                } else break
            } catch (e: Exception) { //to catch the exception throw by mobile value cls
                println("ERROR: ${e.message}")
            }
        }

        while (true) {
            try {
                val newPin = Reader.readLine("Enter new PIN: ")
                card.resetPin(newPin)
                println("PIN reset successfully. Please login again.")
                break
            } catch (e: Exception) {
                println("ERROR: ${e.message}")
            }
        }
    }
}








/*
package atmApplication

object ATM {
    private enum class Flow {
        READ_CARD,
        CHOICE,
        CHECK_BALANCE,
        DEPOSIT,
        WITHDRAW,
        STATEMENT,
        EJECT
    }
    private var currentFlow: Flow = Flow.READ_CARD
    fun start(){
        while (currentFlow != Flow.EJECT) {
            when (currentFlow) {
                Flow.READ_CARD -> {
                    try {
                        if (readCard(DataStore.card)) {
                            Session.login(DataStore.card)
                            currentFlow = Flow.CHOICE
                        } else {
                            println("Enter valid Pin")
                        }
                    } catch (e: Exception) {
                        println("Error: ${e.message}")
                    }
                }
                Flow.CHOICE -> {
                    when (Reader.readInt(
                    """
                        Select your choice:
                            1.  Check Balance
                            2.  Deposit
                            3.  Withdraw
                            4.  Show Mini Statement
                            5.  Eject
                        """.trimIndent())) {
                        1 ->  Flow.CHECK_BALANCE
                        2 ->  Flow.DEPOSIT
                        3 ->  Flow.WITHDRAW
                        4 ->  Flow.STATEMENT
                        5 ->  Flow.EJECT
                        else ->  Flow.CHOICE
                    }

                }
                Flow.CHECK_BALANCE -> {
                    println("Available Balance: ${Session.card!!.account.getBalance()}")
                }
                Flow.DEPOSIT -> {
                    Session.card!!.account.deposit(Reader.readDouble("Enter Amount: "))
                }
                Flow.WITHDRAW -> {
                    try {
                        Session.card!!.account.withdraw(Reader.readDouble("Enter Amount: "))
                    } catch (e: InvalidStateException) {
                        println(e.message)}
                }
                Flow.STATEMENT -> {
                        Session.card!!.account.getStatement()
                }
                Flow.EJECT -> {
                    break
                }
            }
        }
    }
    fun readCard(card : Card) : Boolean {
        return (card.account.validatePin(Reader.readLine("Enter PIN: ")))
    }
}
 */