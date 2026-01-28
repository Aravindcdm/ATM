package atmApplication

import java.time.LocalDate

object DataStore {
    private val accounts = mutableListOf<Account>(
        Account(
            user = User(
                1,
                name = "Aravind",
                mobileNumber = MobileNumber("1234567890")
            ),
            accountNumber = AccountNumber("1010"),
            atmPin = Pin("0000")
        ),
        Account(
            user = User(
                2,
                name = "Raghavan",
                mobileNumber = MobileNumber("1234567890")
            ),
            accountNumber = AccountNumber("2020"),
            atmPin = Pin("1111")
        ),
        Account(
            user = User(
                3,
                name = "xxx",
                mobileNumber = MobileNumber("1234567890")
            ),
            accountNumber = AccountNumber("3030"),
            atmPin = Pin("2222")
        )
    )

    private val cards = mutableListOf(
        Card(
            1,
            accounts[0],
        ),
        Card(
            2,
            accounts[1]
        ),
        Card(
                3,
                accounts[2],
            expiryDate = LocalDate.now().minusDays(1) //    to check card expiry.
        )
    )

    fun findCard(cardNo: Int): Card {
        return cards.firstOrNull { it.cardNumber == cardNo } ?: throw CardNotFoundException("ERROR: Card not found")
    }

    fun findAccount(accountNumber: AccountNumber): Account =
        cards.map { it.account }
            .firstOrNull { it.accountNumber == accountNumber } ?: throw AccountNotFoundException("ERROR: Account not found")

}
