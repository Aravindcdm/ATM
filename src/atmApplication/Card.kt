package atmApplication

import java.time.LocalDate

data class Card(
    val cardNumber: Int,
    val account: Account,
    val expiryDate: LocalDate = LocalDate.now().plusYears(5),
) {
    private var failedAttempts = 0
    private val MAX_ATTEMPTS = 3

    fun verifyPin(pin: String): Boolean {
        if (isExpired()) throw CardExpiredException("Card expired")

        if (account.validatePin(pin)) {
            failedAttempts = 0
            return true
        }

        failedAttempts++
        println("Invalid PIN. Try again-Remaining attempts: ${MAX_ATTEMPTS - failedAttempts}\n")
        if (failedAttempts >= MAX_ATTEMPTS)
            throw MaxPinAttemptsException("Too many wrong attempts")

        return false
    }

    fun resetPin(newPin: String) {
            account.updatePin(newPin)
            failedAttempts = 0
    }

    fun isExpired() = expiryDate.isBefore(LocalDate.now())
}
