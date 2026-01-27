package atmApplication

@JvmInline
value class AccountNumber(val value: String) {
    init {
        require(value.all { it in '0'..'9' }){"Account must contains only digits!"}
        require(value.length == 4){ "Account must be exactly 4 characters long"}
    }
    override fun toString() : String = value
}

