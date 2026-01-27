package atmApplication


object DataStore {
    private val accounts = mutableListOf<Account>(
        Account(
            user = User(
                1,
                name = "Aravind",
                mobileNumber = MobileNumber("1234567890")
            ),
            accountNumber = "1010",
            atmPin = Pin("0000")
        ),
        Account(
            user = User(
                2,
                name = "Raghavan",
                mobileNumber = MobileNumber("1234567890")
            ),
            accountNumber = "2020",
            atmPin = Pin("1111")
        )
    )

    private val cards = mutableListOf(
        Card(
            1,
            accounts[0]
        ),
        Card(
            2,
            accounts[1]
        )
    )

    fun findCard(cardNo: Int): Card? {
        return cards.firstOrNull { it.cardNumber == cardNo } ?: throw CardNotFoundException("ERROR: Card not found")
    }

    fun findAccount(accountNumber: String): Account? =
        cards.map { it.account }
            .firstOrNull { it.accountNumber == accountNumber }

}
