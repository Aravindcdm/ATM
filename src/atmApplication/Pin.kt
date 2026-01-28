package atmApplication
@JvmInline
value class Pin(private val pin: String) {

    init {
        require(pin.all { it in '0'..'9' }) {
            "Pin must contain only digits"
        }
        require(pin.length == 4) {
            "Pin must be exactly 4 characters long"
        }
    }
    fun matches(input: String): Boolean =
        pin == input
    override fun toString(): String = pin
}
