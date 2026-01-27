package atmApplication

import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter


data class Transaction(
    var amount: Double,
    var type: TransactionType,
    //var time : LocalTime = LocalTime.now(),//
    var time: LocalTime = LocalTime.now(),
    var date: LocalDate = LocalDate.now()
) {
//    enum class TransactionType {
//        DEPOSIT,
//        WITHDRAW,
//        TRANSFER_SENT,
//        TRANSFER_RECEIVED,
//    }

    sealed class TransactionType
        data object DEPOSIT : TransactionType()
        data object WITHDRAWAL : TransactionType()
        data class TRANSFER_SENT(val from: String, val to: String) : TransactionType()
        data class TRANSFER_RECEIVED(val from: String, val to: String) : TransactionType()



    override fun toString() = """
        -----------------------------
        Amount : ₹$amount
        Status : $type
        Date   : $date
        Time   : ${time.format(DateTimeFormatter.ofPattern("hh:mm:ss a"))}
        -----------------------------
        """.trimIndent()
// referred: https://medium.com/@arshamjafari85/mastering-date-and-time-handling-in-kotlin-35cc1192d226
}
