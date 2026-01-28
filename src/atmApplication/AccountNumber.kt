package atmApplication

@JvmInline
value class AccountNumber(private val value: String) {
    init {
        require(value.all { it in '0'..'9' }){"Account must contains only digits!"}
        require(value.length == 6){ "Account must be exactly 6 characters long"}
    }
    override fun toString() : String = masked()
    fun masked(): String{
        return "XXX" + value.takeLast(3)
    }
    fun getAccountNumber(): String = value
}

